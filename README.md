# OnjAVA

学习 Bruce Eckel《On Java 8》一书的 Java 练习项目。

## 项目结构

```
OnjAVA/
├── 基础/                      # 基础语法练习
│   ├── A.java                # 对象与引用基础
│   ├── Operator4/            # 运算符相关
│   │   └── PassObject04.java
│   └── arryays/              # 数组与集合
│       └── CollectionComparison.java
└── 进阶/                      # 进阶特性
    └── enums/                # 枚举专题
        ├── OzWitch.java
        └── enums1/
            ├── Burrit02.java
            ├── EnumClass.java
            └── SpicinessEnum.java
```

> 注：包名使用中文（`基础`、`进阶`），是合法的 Java 标识符。

## 环境要求

- **JDK**：8 及以上
- **编译/运行命令**：
  ```bash
  javac 文件名.java
  java   包名.类名
  ```

## 各文件说明

### 基础篇

| 文件 | 内容 |
|---|---|
| [基础/A.java](基础/A.java) | 对象的引用与赋值（`Tank.level`） |
| [基础/Operator4/PassObject04.java](基础/Operator4/PassObject04.java) | 参数传递：按值传递对象引用 |
| [基础/arryays/CollectionComparison.java](基础/arryays/CollectionComparison.java) | 数组与 List 的对比，`Stream.generate` 工厂方法 |

### 进阶篇 - 枚举

| 文件 | 内容 |
|---|---|
| [进阶/enums/OzWitch.java](进阶/enums/OzWitch.java) | 枚举构造器与字段（绿野仙踪女巫） |
| [进阶/enums/enums1/SpicinessEnum.java](进阶/enums/enums1/SpicinessEnum.java) | 最简单的 enum 定义 |
| [进阶/enums/enums1/EnumClass.java](进阶/enums/enums1/EnumClass.java) | Enum 类的能力（`ordinal`、`compareTo`、`valueOf`） |
| [进阶/enums/enums1/Burrit02.java](进阶/enums/enums1/Burrit02.java) | 枚举实现接口 |

## 运行示例

```bash
# 编译并运行 OzWitch
cd 进阶/enums
javac OzWitch.java
java  OzWitch

# 编译并运行 CollectionComparison
cd 基础/arryays
javac CollectionComparison.java
java  基础.arryays.CollectionComparison
```

> 由于包名是中文，IDE 偶尔会出现路径解析乱码（`\x5c` 之类），此时建议直接用命令行 `javac` / `java` 编译运行。
