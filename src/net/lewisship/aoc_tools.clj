(ns net.lewisship.aoc-tools
  (:require [babashka.fs :as fs]
            [clojure.string :as string]))


(defn source-lines
  [ns-str file]
  (let [[_ year day] (re-matches #".*\.aoc(\d+)\.day(\d+)$" ns-str)
        _ (when-not (and year day)
            (throw (ex-info (str "could not identify year and day from namespace: " ns-str)
                            {:ns ns-str})))
        path (str "aoc/" year "/" file "-" day ".txt")]
    (when-not (fs/exists? path)
      (throw (ex-info (str "could not find input file " path)
                      {:year year
                       :day  day
                       :ns   ns-str})))

    (-> (fs/file path)
        slurp
        string/split-lines)))

(defmacro sample
  []
  `(source-lines ~(-> *ns* ns-name str) "sample"))

(defmacro input
  []
  `(source-lines ~(-> *ns* ns-name str) "input"))

(comment
  (sample)
  
  ;
  )
