package app.orchard.tv;

import com.github.tvbox.osc.base.App;

/**
 * 合并工程的主 Application。
 *
 * 继承 TVBox 的 {@link App}，复用其启动初始化（Hawk、播放器、QuickJS、本地 HTTP 服务、
 * 数据库等）；Aerial 桌面自身目前没有 Application 级初始化逻辑。
 */
public class AerialApp extends App {
}
