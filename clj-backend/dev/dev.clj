(ns dev
  (:require [com.stuartsierra.component.repl :as component-repl]
            [clj-backend.config :as config]
            [clj-backend.core :as core]))

(component-repl/set-init
  (fn [_old-system]
    (core/app-system (config/system-config))))
