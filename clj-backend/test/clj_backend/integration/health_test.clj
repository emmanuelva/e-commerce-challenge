(ns clj-backend.integration.health-test
  (:require [clj-backend.core]
            [clj-backend.integration.aux.component :as aux.component]
            [clj-backend.components.pedestal :refer [url-for]]
            [clj-http.client :as client]
            [clojure.test :refer :all]))

(deftest health-test
  (aux.component/with-system
    [sut (clj-backend.core/app-system {:server {:port (aux.component/get-free-port)}})]
    (testing "that health endpoint returns a valid response"
      (is (= {:body   "{\"status\":\"OK\"}"
              :status 200}
             (-> (aux.component/sut->url sut (url-for :health))
                 (client/get {:accept :json})
                 (select-keys [:body :status])))))))
