(ns advent-of-code-2026.day1
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn most-common-ids
  []
  (let [input (->> (io/resource "inputs/day1.txt")
                   slurp
                   str/split-lines
                   (map Integer/parseInt))]

    (println (->> (frequencies input)
                  (sort-by second >)
                  (take 3)
                  (keys)
                  (apply *)))))


(defn less-common-ids
  []
  (let [input (->> (io/resource "inputs/day1.txt")
                   slurp
                   str/split-lines
                   (map Integer/parseInt))]

    (println (->> (frequencies input)
                  (sort-by second)
                  (take 3)
                  (keys)
                  (apply *)))))
