package com.github.tvbox.osc;

import androidx.core.content.FileProvider;

/**
 * TVBox 文件共享用的 FileProvider 占位子类。
 *
 * 壳工程(Aerial)清单中已声明一个 androidx.core.content.FileProvider，
 * 清单合并按 provider 类名归并节点，若 box 库再用同名类会与壳工程的 provider
 * 在 authorities、meta-data 上冲突。这里提供一个独立子类，使两个 provider
 * 在合并后作为各自独立节点保留，authorities 与 paths 互不影响。
 */
public class BoxFileProvider extends FileProvider {
}
