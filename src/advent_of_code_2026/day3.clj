(ns advent-of-code-2026.day3
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn get-input
  []
  (->> (io/resource "inputs/day3.txt")
       slurp
       str/split-lines
       (map vec)))

(defn get-all-tree-cords
  [input]
  (set (for [[row-idx row] (map-indexed vector input)
             [col-idx cell] (map-indexed vector row)
             :when (= cell \#)]
         [row-idx col-idx])))

(defn get-tree-coordinates-by-row
  [input]
  (remove empty?
          (for [[row-idx row] (map-indexed vector input)]
            (for [[col-idx cell] (map-indexed vector row)
                  :when (= cell \#)]
              [row-idx col-idx]))))

(defn check-squares
  [row-coords all-cords]
  (loop [[[y1 x1] & rest-coords] row-coords
         squares 0]
    (println x1)
    (if (empty? rest-coords)
      squares
      (let [add-squares (apply + (map (fn [[y2 x2]]
                                        (let [dist (- x2 x1)
                                              needed-p1 [(+ y1 dist) x1]
                                              needed-p2 [(+ y2 dist) x2]]
                                          (println needed-p1)
                                          (println needed-p2)
                                          (if (and (not= needed-p1 [y1 x1])
                                                   (not= needed-p2 [y2 x2]))
                                            (if (and (contains? all-cords needed-p1)
                                                     (contains? all-cords needed-p2)) 1 0) 0))) rest-coords))]
        (recur rest-coords
               (+ squares add-squares))))))

(defn tree-squares
  [input]
  (let [all-cords (get-all-tree-cords input)
        coords-by-row (get-tree-coordinates-by-row input)]

    (println all-cords)
    (println coords-by-row)

    (loop [rest-rows coords-by-row
           total-squares 0]
      (let [row (first rest-rows)]
        (println row)
        (if (nil? row)
          total-squares
          (let [squares (check-squares row all-cords)]
            (recur (rest rest-rows) (+ total-squares squares))))))))

(defn get-potential-rotated
  [tree all-trees]
  (filter (fn [[y x]]
            (and (> x (second tree))
                 (> y (first tree)))) all-trees))


(defn check-squares-rotated
  [[y1 x1] row-coords all-cords]
  (println (str "PROCESSING [" y1 " " x1 "]"))
  (println "POTENTIAL TREES: " row-coords)
  (apply + (map (fn [[y2 x2]]
                  (let [needed-p1 [(+ y1 (- x2 x1)) (- x1 (- y2 y1))]
                        needed-p2 [(- y2 (- x1 x2)) (+ x2 (- y1 y2))]]
                    (println needed-p1)
                    (println needed-p2)
                    (if (and (contains? all-cords needed-p1)
                             (contains? all-cords needed-p2)) 1 0))) row-coords)))

(defn tree-squares-rotated
  [input]
  (let [all-cords (get-all-tree-cords input)]

    (println all-cords)

    (loop [rest-coords all-cords
           total-squares 0]
      (let [coord (first rest-coords)]
        (if (nil? coord)
          total-squares
          (let [potential-trees (get-potential-rotated coord all-cords)
                squares (check-squares-rotated coord potential-trees all-cords)
                ]
            (recur (rest rest-coords) (+ total-squares squares))))))))

(comment
  ; Prob 1
  (tree-squares (get-input))

  ; Prob 2
  (let [input (get-input)]
    (+ (tree-squares input)
       (tree-squares-rotated input)))
  )
