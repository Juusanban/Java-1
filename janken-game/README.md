# Janken Game

Javaで作成したコンソール型のじゃんけんゲームです。

プレイヤーとコンピューターがじゃんけんを行い、先に3回勝った方が勝利になります。

## Features

* プレイヤー名の入力
* グー・チョキ・パーの選択
* コンピューターの手をランダムに決定
* じゃんけんの勝敗判定
* 現在のスコア表示
* 先に3勝した方を勝者として表示
* 入力値チェック

## Technologies

* Java
* Console Application
* Scanner
* Random
* Class
* Constructor
* Encapsulation
* Getter
* Method
* if / else
* switch
* while loop

## File Structure

janken-game/
├── Main.java
├── Player.java
├── JankenGame.java
└── README.md

## How to Run

このプロジェクトは、Javaのコンソールアプリケーションです。

以下のファイルを同じフォルダに置いて実行します。

* Main.java
* Player.java
* JankenGame.java

コンパイル：

javac Main.java Player.java JankenGame.java

実行：

java Main

## Game Rule

プレイヤーは次の3つの手から1つを選びます。

1. グー
2. チョキ
3. パー

コンピューターの手はランダムに決まります。

勝敗ルールは以下の通りです。

* グーはチョキに勝つ
* チョキはパーに勝つ
* パーはグーに勝つ
* 同じ手の場合はあいこ

先に3回勝った方がゲームの勝者になります。

## Purpose

このプロジェクトは、Javaの基本文法とオブジェクト指向の基礎を確認するために作成しました。

特に、クラス、インスタンス、コンストラクタ、privateフィールド、メソッド、条件分岐、switch文、while文、Scanner、Randomを使って、簡単なゲームアプリケーションを作成することを目的としています。

## Learned Points

このプロジェクトを通して、以下の内容を学習しました。

* クラスを使ったデータ管理
* コンストラクタによる初期化
* privateフィールドによるカプセル化
* getterメソッドによる値の取得
* メソッドを使った処理の分割
* Randomクラスによるランダム処理
* Scannerによるキーボード入力
* if文による勝敗判定
* switch文による手の表示
* while文によるゲームの繰り返し
* 入力値チェック

## Main Classes

### Main.java

プログラムの開始地点です。

プレイヤー名を入力し、JankenGameクラスのオブジェクトを作成してゲームを開始します。

### Player.java

プレイヤーの名前と勝利数を管理するクラスです。

### JankenGame.java

じゃんけんゲーム全体の処理を管理するクラスです。

プレイヤーの入力、コンピューターの手の決定、勝敗判定、スコア表示、最終結果の表示を行います。
