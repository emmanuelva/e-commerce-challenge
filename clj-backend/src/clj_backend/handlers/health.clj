(ns clj-backend.handlers.health
  (:require [clj-backend.handlers.helpers :as handlers.helpers]))

(defn respond-ok
  [_]
  (handlers.helpers/ok {:status "OK"}))
