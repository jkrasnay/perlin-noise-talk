(ns main
  (:require
    [reagent.core :as r]
    [reagent.dom :as rdom]))


(defonce state (r/atom {:slide 0}))


;;-- Components ----------------------------------------------------------


(defn backdrop
  [& children]
  (into [:div
         {:class ["absolute inset-0 flex flex-col items-center justify-center"
                  "bg-sky-200"]}]
        children))


(defn slide
  [{:keys [heading]} & children]
  (into [:div
         {:class ["border-3 border-gray-600 rounded-3xl shadow-lg shadow-gray-400"
                  "w-200 h-120"
                  "bg-white p-4"
                  "oregano text-2xl"]}
         [:h1 {:class ["text-3xl font-bold mb-4"]} heading]]
        children))


;;-- Introduction ----------------------------------------------------------


(defn intro-slide
  []
  [slide {:heading "Introduction"}
   [:p "Perlin noise is an algorithm for generating clumpy random numbers."]
   [:p "Used in CGI to generate realistic representations of natural phenomena."]
   (into [:div.flex.mt-8.gap-8]
         (for [[src label] [["images/clouds.png" "Clouds"]
                            ["images/terrain.png" "Terrain"]
                            ["images/fire.png" "Fire"]
                            ["images/hand-drawn-lines.png" "Hand-drawn Lines"]]]
           [:div
            [:img.rounded-md {:src src}]
            [:div.text-center label]]))])


;;-- Inventor ----------------------------------------------------------


(defn inventor-slide
  []
  [slide {:heading "Inventor"}
   [:p "Invented by Ken Perlin, CS professor at NYU, for the 1982 movie Tron."]
   [:p "Won an Academy Award in 1997 for the algorithm."]])


;;-- Definition ----------------------------------------------------------


(defn definition-slide
  []
  [slide {:heading "Definition"}
   "Perlin noise is an algorithm for generating clumpy random numbers."])


;;-- Entry Point ----------------------------------------------------------


(def slides
  [intro-slide
   inventor-slide
   definition-slide])


(defn app
  []
  [backdrop
   [:h1
    {:class ["oregano text-4xl font-bold py-4 cursor-pointer"]
     :on-click #(swap! state assoc :slide 0)}
    "Perlin Noise"]
   [(get slides (:slide @state))]
   [:div {:class ["flex flex-row"
                  "oregano font-bold text-3xl"
                  "w-200 py-4"]}
    (when (> (:slide @state) 0)
      [:button {:class ["cursor-pointer"] :on-click #(swap! state update :slide dec)} "< previous"])
    [:div.flex-auto]
    (when (< (:slide @state) (dec (count slides)))
      [:button {:class ["cursor-pointer"] :on-click #(swap! state update :slide inc)} "next >"])
    ]])


(rdom/render [app] (.getElementById js/document "app"))
