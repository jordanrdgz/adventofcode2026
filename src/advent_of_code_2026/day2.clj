(ns advent-of-code-2026.day2
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def waypoints ["r" "o" "y" "g" "b" "v"])
(def waypoints-dist ["r" "v" "b" "g" "y" "o"])

(defn get-input []
  (-> (io/resource "inputs2026/day2.txt")
      slurp
      (str/split #"")))

(defn sort-input
  [input]
  (let [frq (frequencies input)]
    (reduce (fn [acc k]
              (if (nil? (get frq k))
                acc
                (concat acc (repeat (get frq k) k))))
            []
            waypoints-dist)))

(defn robot-program
  [input]
  (println input)
  (loop [wps waypoints
         program input
         steps 0]
    (if (zero? (count program))
      steps
      (let [waypoint (first program)
            parts (partition-by #{waypoint} wps)
            f (first parts)
            add-steps (if (and (= 1 (count f)) (= waypoint (first f))) (count wps) (count f))
            tw (take-while (complement #{waypoint}) wps)
            nwp (if (and (= 1 (count f)) (= waypoint (first f))) wps (concat (flatten (rest parts)) tw))]

        (println "-------------------------")
        (println wps)
        (println waypoint)
        (println parts)
        (println add-steps)
        (println tw)
        (println nwp)
        (println "-------------------------")

        (recur nwp
               (rest program)
               (+ steps add-steps)
               )))))

(comment
  ; Part 1
  (robot-program (get-input))
  ; Part 2
  (robot-program (sort-input (get-input))))
