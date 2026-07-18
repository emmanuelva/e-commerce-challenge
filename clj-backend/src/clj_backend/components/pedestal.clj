(ns clj-backend.components.pedestal
  (:require [clj-backend.routes]
            [com.stuartsierra.component :as component]
            [io.pedestal.http.route :as route]
            [io.pedestal.http.http-kit :as hk]
            [io.pedestal.connector :as conn]
            [io.pedestal.interceptor :as interceptor]
            [io.pedestal.http.content-negotiation :as content-negotiation]))

(def url-for (route/url-for-routes (route/expand-routes clj-backend.routes/routes)))

(def content-negotiation-interceptor
  (content-negotiation/negotiate-content ["application/json"]))

(defrecord PedestalComponent
  [config
   in-memory-state-component]
  component/Lifecycle

  (start [component]
    (println ";; Starting PedestalComponent")
    (let [server (-> {:host "localhost"
                      :type   :jetty
                      :join?  false
                      :port   (-> config :server :port)
                      :router :map-tree
                      :secure-headers {:content-security-policy-settings {:object-src "none"}}}
                     (conn/with-default-interceptors)
                     (update :interceptors concat
                             [content-negotiation-interceptor])
                     (conn/with-routes clj-backend.routes/routes)
                     (hk/create-connector nil)
                     (conn/start!))]
      (assoc component :connector server)))

  (stop [component]
    (println ";; Stopping PedestalComponent")
    (when-let [connector (:connector component)]
      (conn/stop! connector))
    (assoc component :connector nil)))

(defn new-pedestal-component
  [config]
  (map->PedestalComponent {:config config}))
