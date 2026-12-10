package com.muedsa.tvbox.api.plugin

import com.muedsa.tvbox.api.service.IMainScreenService
import com.muedsa.tvbox.api.service.IMediaCatalogService
import com.muedsa.tvbox.api.service.IMediaDetailService
import com.muedsa.tvbox.api.service.IMediaSearchService

abstract class IPlugin(var tvBoxContext: TvBoxContext) {
    abstract var options: PluginOptions

    abstract suspend fun onInit()

    abstract suspend fun onLaunched()

    /**
     * 宿主在切换插件、卸载或覆盖安装前调用，用于协作式释放插件持有的资源。
     * 默认空实现，旧插件无需改动即可继续运行；插件可按需覆盖。
     */
    open suspend fun onDestroy() {}

    abstract fun provideMainScreenService(): IMainScreenService

    abstract fun provideMediaDetailService(): IMediaDetailService

    abstract fun provideMediaSearchService(): IMediaSearchService

    abstract fun provideMediaCatalogService(): IMediaCatalogService
}