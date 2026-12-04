(ns aoc.day-two
  (:require [clojure.string :as str]))

(def rainbow "roygbv")
(def long-rainbow "rvbgyo")

(defn find-distance
  [position destination]
  (let [position-ix (str/index-of rainbow position)
        destination-ix (str/index-of rainbow destination)
        adder (if (<= destination-ix position-ix) 6 0)]
    (+ adder (- destination-ix position-ix))))

(defn reducer
  [[position distance-traveled] [next-destination _]]
  [next-destination (+ (find-distance position next-destination) distance-traveled)])

(defn -part1
  []
  (let [instructions (str/split (str/trim (slurp "resources/day_two_input.txt")) #"")
        prepped-instructions (map (fn [x] [x 0]) instructions) ; mapping into simple arrays so I can keep a count functionally
        [final-position distance-traveled] (reduce reducer ["r" 0] prepped-instructions)]
    (println [final-position distance-traveled])))


(defn -part2
  []
  (let [instructions (str/split (str/trim (slurp "resources/day_two_input.txt")) #"")
        long-sorted-instructions (sort-by #(str/index-of long-rainbow %) instructions)
        prepped-instructions (map (fn [x] [x 0]) long-sorted-instructions) ; mapping into simple arrays to hold functional "memory"
        [final-position distance-traveled] (reduce reducer ["r" 0] prepped-instructions)]
    (println [final-position distance-traveled])))

(comment
  (-part1)
  (-part2)
  (find-distance "v" "b")
  (reducer ["r" 0] ["y" 0]))
