# Introduction

各プログラミング言語の環境を AtCoder 用にセットアップする

# Setup

## 自動化ツールの導入

sample 問題のテスト、コードの提出を自動で行いたいので、[atcoder-cli](https://github.com/Tatamo/atcoder-cli)と[online-judge-tools](https://github.com/online-judge-tools/oj)を導入する。

以下のコマンドからそれぞれのツールをインストールする。

- atcoder-cli

```bash
npm install -g atcoder-cli
```

- online-judge-tools

online-judge-tools はかなり古いツールであるため、python3.9 以前でしか使えない。その為、まず python3.9 をインストールする。

```bash
sudo apt update
sudo apt install python3.9 python3.9-venv python3.9-dev
```

python3.9 を指定して pipx で online-judge-tools をインストールする。

```bash
pipx install --python python3.9 online-judge-tools
```

### ツールの使用方法

ツールはターミナル上で以下のようなコマンドとして使用される。

```bash
atcoder-cli -> acc
online-judge-tools -> oj
```

acc で AtCoder にログイン

```bash
acc login
```

oj で AtCoder にログイン

```bash
oj login https://beta.atcoder.jp/
```

コンテスト用のディレクトリを作成する

```bash
acc new <contestID>
// 例： acc new abc382
```

問題のディレクトリにファイルを作成する
作成したコードをテストする

```bash
// case python
oj t -c "python main.py" -d ./tests/

// case typescript
oj t -c 'sh -c "npx ts-node main.ts"' -d ./tests/

// case java
oj t -c "java Main.java" -d ./tests/

```

コードを提出する

```bash
// case python
acc s -- main.py --language 5055

// case typescript
acc s -- main.ts --language 5058

// case java
acc s -- Main.java --language 5005

```

## 1, Python

uv を使って環境を構築する。

```bash
// uvインストール方法
brew install uv
```

環境の初期化

```bash
uv init
```

仮想環境の作成

```bash
uv sync
```

## 2, TypeScript

node を使って環境構築

```bash
node init -y
```

TypeScript のインストール

```bash
npm i -D typescript
npm i --save-dev @types/node
```

tsconfig.json の作成

```bash
npx tsc --init
```

## 3, Java

openJDK があれば良い
