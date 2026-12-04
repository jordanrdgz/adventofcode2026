(ns advent-of-code-2026.day4
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn get-input
  []
  (->> (io/resource "inputs/day4.txt")
       slurp
       str/split-lines))

(defn pad-row [len fill row]
  (concat row (repeat (max 0 (- len (count row))) fill)))

(defn no-collision? [rows]
  (if (empty? rows)
    true
    (let [max-len (apply max (map count rows))
          padded (map #(pad-row max-len \? %) rows)]
      (every? (fn [col]
                (let [letters (remove #{\?} col)]
                  (or (<= (count letters) 1)
                      (apply = letters))))
              (apply map vector padded)))))

(defn find-small-sequence
  [barcode]
  (loop [start-idx 1
         stop false
         total-instructions 0]
    (if (true? stop)
      ;(do (println barcode " -> " total-instructions)
      ;    total-instructions)
      total-instructions
      (let [parts (partition-all start-idx barcode)
            filtered-parts (remove #(every? #{\?} %) parts)
            stop (if (empty? filtered-parts)
                   true
                   (no-collision? filtered-parts))]
        ;(println parts)
        ;(println filtered-parts)
        ;(println stop)
        (recur (inc start-idx)
               stop
               start-idx)))))


(comment
  (apply + (map find-small-sequence (get-input)))

  (find-small-sequence (apply concat (get-input)))
  )
