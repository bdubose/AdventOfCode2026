(ns aoc.day-one
  (:require [clojure.string :as str]))

(defn entry-count
  [[entry col]]
  [(Integer/parseInt entry) (count col)])

(defn -part1
  []
  (let [processed-content (-> "resources/day_one_input.txt"
                              slurp
                              (str/split #"\n"))]
    (->> processed-content
         (group-by identity)
         (map entry-count)
         (sort-by #(get % 1))
         reverse
         (take 3)
         (map first)
         (reduce *)
         (println))))

(defn -part2
  []
  (let [processed-content (-> "resources/day_one_input.txt"
                              slurp
                              (str/split #"\n"))]
    (->> processed-content
         (group-by identity)
         (map entry-count)
         (sort-by #(get % 1))
         (take 3)
         (map first)
         (reduce *)
         (println))))

(comment
  (-part1)
  (-part2))

