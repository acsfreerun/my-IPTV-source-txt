# 嗷呜接口本地包

文件说明

- easytv.json 是本地直连配置，引用 aowu-real-spider.jar，并将全部 88 个 API 名称映射到解密包中的直接类名。
- 新增的次元城、NBA 录播、红果短剧分别引用 ./js/CYC.js、./js/NBA录播.js、./py/红果.py，脚本已随 Aowu 文件夹提供。
- 这三个站点的 ext 默认留空。次元城把普通字符串 ext 当作登录令牌，填写 CYC 会影响鉴权。NBA 的可选参数为 JSON 对象，红果使用脚本默认配置。它们保留站内关键词搜索，同时关闭快速全站聚合，避免外部壳并发调用脚本时互相影响。
- aowu-real-spider.jar 是带 classes.dex、Android native 资源和清单的本地载荷。
- easytv-wrapper.json 保留 Amns 包装器形式，引用 aowu-spider.jar。该包装器会按原有逻辑动态加载内层插件。
- 嗷呜解密.json 是收到的原始配置副本。
- aowu-real-decrypted-payload.zip 是解密载荷原始副本，aowu-real-inner.jar 是 AowuPlayer 桥接器转换出的 Java 类 JAR。
- jar的源代码/aowu_spider_jadx 保存 122 个外层包装类和资源。
- jar的源代码/aowu_real_pkg_jadx 保存 579 个内层实现类。默认输出里有 113 个方法占位提示。fallback-simple 下放了 86 个类的简化模式输出，对应方法没有占位提示，但采用标签和 goto 控制流，不能直接编译。

导入方式

保持 Aowu 文件夹名并把整个文件夹放到 TV 壳可访问的本地目录。TVBox、影视仓、NewBox 可使用 clan://localhost/Aowu/easytv.json。Fongmi 系壳可使用 file://Aowu/easytv.json。

Windows AowuPlayer 在“源管理”中添加本地配置，选择 Aowu/easytv.json。本包新增脚本需要播放器支持 type=3 的 JavaScript ES 模块和 Python Spider。次元城、NBA 使用播放器内置的 assets://js/lib/cat.js，红果需要 Python 3.10 或以上以及 requests。

在线订阅也可使用此配置，播放器会相对 easytv.json 的地址加载 js 和 py 下的脚本。发布时需要一起上传这三个脚本及 JAR。替换后重新加载订阅，使播放器读取更新后的站点列表。

源码说明

Java 文件由 JADX 1.5.3 从 DEX 反编译生成，不是原始工程源码。站点实现含有混淆命名。配置结构、API 类名映射、载荷 MD5 和 ZIP 内部结构已核验，尚未在独立 TV 壳上完成运行验证。
