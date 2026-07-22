(ns clj-backend.core
  (:require [clj-backend.components.pedestal :as components.pedestal]
            [clj-backend.components.datasource :as components.datasource]
            [com.stuartsierra.component :as component]))

(defn app-system
  [config]
  (component/system-map
    :data-source (components.datasource/datasource-component config)
    :pedestal-component
    (component/using
      (components.pedestal/new-pedestal-component config)
      [:data-source])))
