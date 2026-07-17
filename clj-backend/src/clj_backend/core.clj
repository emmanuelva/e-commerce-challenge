(ns clj-backend.core
  (:require [clj-backend.components.pedestal :as components.pedestal]
            [com.stuartsierra.component :as component]))

(defn app-system
  [config]
  (component/system-map
    :pedestal-component
    (component/using
      (components.pedestal/new-pedestal-component config)
      [])))
