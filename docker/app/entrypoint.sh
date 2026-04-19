#!/usr/bin/env bash

# エラーが起きたらその時点で止める
set -e

# 作業ディレクトリへ移動
cd /workspace

echo "Starting Gradle continuous compile..."

# Java / resources の変更を監視しながら再コンパイルする
# これにより class ファイルが更新され、
# DevTools が変更を検知しやすくなる
./gradlew classes --continuous --no-daemon &
GRADLE_CONT_PID=$!

echo "Starting Spring Boot app..."

# Spring Boot を開発起動する
# デバッグ設定は bootRun にだけ付ける
# → classes --continuous 側と 5005 を取り合わない
./gradlew bootRun --no-daemon \
  -Dspring-boot.run.jvmArguments="-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005"

# コンテナ終了時にバックグラウンドの continuous build も止める
trap "kill ${GRADLE_CONT_PID}" EXIT