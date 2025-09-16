(ns app.core
  (:require [reagent.dom.client :as rdom]
            [reagent.core :as r]))

(defonce root
  (rdom/create-root
   (.getElementById js/document "app")))

(defn app []
  [:<>
   [:h1 "Hello World!"]
   [:button "Hello"]])

(defn ^:dev/after-load reload!
  []
  (rdom/render root [app])
  (js/console.log "reloaded"))

(defn ^:export init!
  []
  (js/console.log "application starting")
  (reload!))
