# 待办清单 Android App Demo

一个简单的本地待办清单应用，数据存储在 SQLite（Room）。

## 功能
- ✅ 添加待办事项
- ☑️ 标记完成/未完成（带删除线效果）
- 🗑️ 删除单条待办
- 🧹 一键清除所有已完成

## 技术栈
- Kotlin
- Android SDK 34
- Room（SQLite 持久化）
- ViewBinding
- LiveData + Coroutines

## 如何运行

### 1. 用 Android Studio 打开项目
打开 Android Studio → File → Open → 选择 `android-todo-demo` 文件夹

### 2. 同步 Gradle
Android Studio 会自动提示 Sync Now，等待完成

### 3. 运行
- 连接真机或启动模拟器
- 点击 Run ▶️（Shift + F10）

## 项目结构

```
android-todo-demo/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/todolist/
│       │   ├── MainActivity.kt        # 主界面
│       │   ├── Todo.kt                # 数据模型
│       │   ├── TodoDao.kt             # 数据库操作
│       │   ├── TodoDatabase.kt        # Room 数据库
│       │   ├── TodoAdapter.kt        # RecyclerView 适配器
│       │   ├── TodoViewModel.kt       # ViewModel
│       │   └── TodoApplication.kt     # Application 类
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml   # 主界面布局
│           │   └── item_todo.xml       # 列表项布局
│           └── values/
│               ├── strings.xml
│               └── themes.xml
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## 截图预览

```
┌─────────────────────────┐
│  待办清单                │
│                         │
│  [输入待办...    ] [添加]│
│                         │
│  ☐ 买早餐               │
│  ☑ ~~洗衣服~~      [🗑]  │
│  ☐ 写代码          [🗑]  │
│                         │
│  [清除已完成]            │
└─────────────────────────┘
```
