(ns clj-backend.integration.service-test
  (:require [clj-backend.core]
            [clj-backend.integration.aux.component :as aux.component]
            [clj-backend.components.pedestal :refer [url-for]]
            [clj-http.client :as client]
            [clojure.test :refer :all]))

(deftest content-negotiation-test
  (aux.component/with-system
    [sut (clj-backend.core/app-system {:server {:port (aux.component/get-free-port)}})]
    (testing "only application/json is accepted"
      (is (= {:body   "{\"status\":\"OK\"}"
              :status 200}
             (-> (aux.component/sut->url sut (url-for :health))
                 (client/get {:accept           :json
                              :throw-exceptions false})
                 (select-keys [:body :status]))))
      (is (= {:body   "Not Acceptable"
              :status 406}
             (-> (aux.component/sut->url sut (url-for :health))
                 (client/get {:accept           :edn
                              :throw-exceptions false})
                 (select-keys [:body :status])))))))
