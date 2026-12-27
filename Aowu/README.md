# 嗷呜接口本地包

文件说明

- easytv.json 是本地直连配置，引用 aowu-real-spider.jar，并将全部 88 个 API 名称映射到解密包中的直接类名。
- aowu-real-spider.jar 是带 classes.dex、Android native 资源和清单的本地载荷。
- easytv-wrapper.json 保留 Amns 包装器形式，引用 aowu-spider.jar。该包装器会按原有逻辑动态加载内层插件。
- 嗷呜解密.json 是收到的原始配置副本。
- aowu-real-decrypted-payload.zip 是解密载荷原始副本，aowu-real-inner.jar 是 AowuPlayer 桥接器转换出的 Java 类 JAR。
- jar的源代码/aowu_spider_jadx 保存 122 个外层包装类和资源。
- jar的源代码/aowu_real_pkg_jadx 保存 579 个内层实现类。默认输出里有 113 个方法占位提示。fallback-simple 下放了 86 个类的简化模式输出，对应方法没有占位提示，但采用标签和 goto 控制流，不能直接编译。

导入方式

保持 Aowu 文件夹名并把整个文件夹放到 TV 壳可访问的本地目录。TVBox、影视仓、NewBox 可使用 clan://localhost/Aowu/easytv.json。Fongmi 系壳可使用 file://Aowu/easytv.json。

源码说明

Java 文件由 JADX 1.5.3 从 DEX 反编译生成，不是原始工程源码。站点实现含有混淆命名。配置结构、API 类名映射、载荷 MD5 和 ZIP 内部结构已核验，尚未在独立 TV 壳上完成运行验证。
