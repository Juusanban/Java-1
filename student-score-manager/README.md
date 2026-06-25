# Student Score Manager

Javaで作成したコンソール型の学生成績管理アプリケーションです。

このアプリケーションでは、学生データを配列で管理し、学生一覧の表示、ID検索、点数変更、クラス平均の計算、最高得点の学生の表示を行うことができます。

## Features

- 学生一覧の表示
- 学生IDによる検索
- 国語・数学・英語の点数変更
- 合計点の計算
- 平均点の計算
- 評価の判定
- クラス平均の表示
- 最高得点の学生の表示
- 入力値チェック

## Technologies

- Java
- Console Application
- Scanner
- Array
- Class
- Constructor
- Encapsulation
- Getter
- Setter
- Method
- if / else
- switch
- for loop
- while loop

## File Structure

student-score-manager/
├── Main.java
├── Student.java
└── README.md

## How to Run

このプロジェクトは、Javaのコンソールアプリケーションです。

以下のファイルを同じフォルダに置いて実行します。

- Main.java
- Student.java

コンパイル：

javac Main.java Student.java

実行：

java Main

## Menu

実行すると、次のメニューが表示されます。

1. 学生一覧を表示
2. 学生IDで検索
3. 点数を変更
4. クラス平均を表示
5. 最高得点の学生を表示
0. 終了

番号を入力すると、それぞれの処理が実行されます。

## Student Data

初期データとして、5人の学生が登録されています。

各学生は以下の情報を持っています。

- ID
- 名前
- 国語の点数
- 数学の点数
- 英語の点数

## Grade Rule

平均点によって評価を判定します。

- 80点以上: A
- 70点以上: B
- 60点以上: C
- 60点未満: D

## Purpose

このプロジェクトは、Javaの基本文法とオブジェクト指向の基礎を確認するために作成しました。

特に、クラス、インスタンス、配列、メソッド、カプセル化、条件分岐、繰り返し処理を組み合わせて、簡単な成績管理アプリケーションを作成することを目的としています。

## Learned Points

このプロジェクトを通して、以下の内容を学習しました。

- クラスを使ったデータ管理
- コンストラクタによる初期化
- privateフィールドによるカプセル化
- getterメソッドによる値の取得
- setterメソッドによる値の変更
- 配列を使った複数データの管理
- for文による繰り返し処理
- while文によるメニュー処理
- switch文による機能選択
- if文による条件判定
- Scannerによるキーボード入力
- 入力値チェック