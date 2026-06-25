# Java Algorithm Lab

Javaで作成したコンソール型のアルゴリズム練習アプリケーションです。

このアプリケーションでは、最大公約数、素数判定、素数一覧、フィボナッチ数列、九九表、線形探索、二分探索、階乗、再帰処理をメニューから実行できます。

## Features

* 最大公約数の計算
* 素数判定
* 素数一覧の表示
* フィボナッチ数列の表示
* 九九表の表示
* 線形探索
* 二分探索
* 階乗の計算
* 再帰によるフィボナッチ数の計算
* 再帰による最大公約数の計算
* 入力値チェック

## Technologies

* Java
* Console Application
* Scanner
* Method
* Static Method
* Array
* if / else
* switch
* for loop
* while loop
* Recursion

## File Structure

java-algorithm-lab/
├── Main.java
├── NumberAlgorithms.java
├── SearchAlgorithms.java
├── RecursionExamples.java
└── README.md

## How to Run

このプロジェクトは、Javaのコンソールアプリケーションです。

以下のファイルを同じフォルダに置いて実行します。

* Main.java
* NumberAlgorithms.java
* SearchAlgorithms.java
* RecursionExamples.java

コンパイル：

javac Main.java NumberAlgorithms.java SearchAlgorithms.java RecursionExamples.java

実行：

java Main

## Menu

実行すると、次のメニューが表示されます。

1. 最大公約数を計算
2. 素数を判定
3. 素数一覧を表示
4. フィボナッチ数列を表示
5. 九九表を表示
6. 線形探索
7. 二分探索
8. 階乗を計算
9. 再帰でフィボナッチ数を計算
10. 再帰で最大公約数を計算
11. 終了

## Purpose

このプロジェクトは、Javaの基本文法と基本的なアルゴリズムを確認するために作成しました。

特に、メソッド、配列、条件分岐、繰り返し処理、探索処理、再帰処理を使い、複数のアルゴリズムをメニュー形式で実行できるようにしました。

## Learned Points

このプロジェクトを通して、以下の内容を学習しました。

* メソッドを使った処理の分割
* staticメソッドの使い方
* for文とwhile文による繰り返し処理
* if文による条件判定
* switch文によるメニュー処理
* 配列の基本操作
* 線形探索の仕組み
* 二分探索の仕組み
* 再帰処理の基本
* Scannerによるキーボード入力
* 入力値チェック

## Algorithms

### 最大公約数

2つの整数の最大公約数を計算します。

while文を使う方法と、再帰を使う方法の2種類を実装しています。

### 素数判定

入力された数値が素数かどうかを判定します。

2未満の数は素数ではありません。

### フィボナッチ数列

指定された個数のフィボナッチ数列を表示します。

また、再帰を使って指定された番号のフィボナッチ数を計算する機能もあります。

### 探索

配列の中から指定された数値を探します。

線形探索では、配列の先頭から順番に調べます。

二分探索では、ソート済みの配列を半分ずつ分けながら調べます。

### 再帰

階乗、フィボナッチ数、最大公約数を再帰メソッドで計算します。
