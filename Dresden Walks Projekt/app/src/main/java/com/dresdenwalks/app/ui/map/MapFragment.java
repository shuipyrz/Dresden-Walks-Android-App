package com.dresdenwalks.app.ui.map;

import androidx.fragment.app.Fragment;

import com.dresdenwalks.app.R;

/**
 * 地图主页面。
 *
 * 目前只负责加载地图占位布局。
 * 后续将在这个类中实现：
 *
 * 1. Google Maps SDK 集成
 * 2. 地图初始化
 * 3. GPS 定位
 * 4. 景点 Marker
 * 5. 步行路线展示
 */
public class MapFragment extends Fragment {

    /**
     * 无参数构造方法。
     *
     * 调用父类 Fragment 的构造方法，
     * 指定当前页面使用的 XML 布局。
     */
    public MapFragment() {
        super(R.layout.fragment_map);
        /**
         * 告诉 Android：当这个 Fragment 被创建时，
         * 需要加载 fragment_map.xml 作为自己的用户界面。
         */
    }
}