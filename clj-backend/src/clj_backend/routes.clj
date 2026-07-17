(ns clj-backend.routes
  (:require [clj-backend.handlers.health :as handlers.health]))

(def routes
  #{["/health" :get handlers.health/respond-ok :route-name :health]})
