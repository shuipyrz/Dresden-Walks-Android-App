//1. 加载主页面布局。
//2. 绑定 Toolbar、DrawerLayout 和底部导航栏。
//3. 处理页面切换。
//4. 展开和关闭侧边菜单。
//5. 更新底部导航栏的选中状态。
//6. 保存当前页面状态。
package com.dresdenwalks.app;

// Android 基础组件
import android.os.Bundle;

// AndroidX 组件
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

// Material Design 界面组件
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.navigation.NavigationView;

// 导入三个主页面
import com.dresdenwalks.app.ui.map.MapFragment;
import com.dresdenwalks.app.ui.filter.FilterFragment;
import com.dresdenwalks.app.ui.favorites.FavoritesFragment;


/**
 * App 的主 Activity。
 *
 * 负责公共导航框架和 Fragment 页面切换，
 * 不直接处理地图、数据库或路线规划等业务逻辑。
 */
public class MainActivity extends AppCompatActivity {

    // 左侧抽屉菜单容器
    private DrawerLayout drawerLayout;

    // 底部导航栏
    private BottomNavigationView bottomNavigation;

    // 左侧菜单
    private NavigationView navigationView;

    // 顶部工具栏
    private MaterialToolbar toolbar;

    // 保存页面选中状态时使用的 Key
    private static final String STATE_SELECTED_TAB = "selected_tab";

    // 当前显示的页面 ID
    // 默认使用 -1，表示尚未加载页面
    private int currentTab = -1;


    /**
     * Activity 创建时调用。
     * 在这里完成整个 App 的初始化。
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        // 启用 Edge-to-Edge 显示方式
        EdgeToEdge.enable(this);

        // 加载主页面 XML 布局
        setContentView(R.layout.activity_main);

        // 处理状态栏、导航栏等系统区域
        setupWindowInsets();

        // 将 Java 变量与 XML 控件绑定
        initializeViews();

        // 初始化顶部工具栏
        setupToolbar();

        // 初始化底部导航栏
        setupBottomNavigation();

        // 初始化侧边菜单
        setupDrawerNavigation();

        // 初始化返回按钮处理逻辑
        setupBackNavigation();

        // 第一次启动时，默认显示 Map 页面
        if (savedInstanceState == null) {

            showPage(R.id.nav_map);

        } else {

            // 屏幕旋转或 Activity 重建后，
            // 恢复之前选中的页面
            int savedTab = savedInstanceState.getInt(
                    STATE_SELECTED_TAB,
                    R.id.nav_map
            );

            // FragmentManager 通常会自动恢复原有 Fragment。
            // 已恢复时，不需要重新创建页面。
            Fragment restoredFragment =
                    getSupportFragmentManager()
                            .findFragmentById(R.id.fragment_container);

            if (restoredFragment != null) {

                currentTab = savedTab;
                updateNavigationState(savedTab);

            } else {

                showPage(savedTab);
            }
        }
    }


    /**
     * 处理 Android 的系统栏间距。
     *
     * 防止顶部工具栏被状态栏遮挡，
     * 防止底部导航栏与系统手势导航区域重叠。
     */
    private void setupWindowInsets() {

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (view, insets) -> {

                    // 获取系统栏与屏幕刘海等安全区域
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                                    | WindowInsetsCompat.Type.displayCutout()
                    );

                    // 为根布局增加相应的 Padding
                    view.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    // 根布局已处理系统栏间距，
                    // 避免内部导航控件重复增加相同的间距。
                    return WindowInsetsCompat.CONSUMED;
                }
        );
    }


    /**
     * 获取 activity_main.xml 中的控件。
     *
     * findViewById() 通过 XML 中定义的 ID，
     * 找到对应的界面组件。
     */
    private void initializeViews() {

        drawerLayout = findViewById(R.id.drawer_layout);

        bottomNavigation = findViewById(R.id.bottom_navigation);

        navigationView = findViewById(R.id.navigation_view);

        toolbar = findViewById(R.id.toolbar);
    }


    /**
     * 控制侧边菜单的打开与关闭。
     */
    private void setupToolbar() {

        // 点击顶部菜单按钮，打开侧边菜单。
        toolbar.setNavigationOnClickListener(view ->
                drawerLayout.openDrawer(GravityCompat.START));

        // Header 中的关闭按钮，从 NavigationView 的 Header 获取。
        navigationView.getHeaderView(0)
                .findViewById(R.id.btn_close_drawer)
                .setOnClickListener(view ->
                        drawerLayout.closeDrawer(GravityCompat.START));
    }


    /**
     * 设置底部导航栏的点击事件。
     *
     * 每当用户选择 Map、Filter 或 Favorites，
     * 就将菜单 ID 传递给 showPage() 方法。
     */
    private void setupBottomNavigation() {

        bottomNavigation.setOnItemSelectedListener(item -> {

            int itemId = item.getItemId();

            return showPage(itemId);
        });

        // 重复点击当前页面时，不重新创建 Fragment
        bottomNavigation.setOnItemReselectedListener(item -> {
            // 暂时不执行任何操作
        });
    }


    /**
     * 处理左侧菜单的四个辅助功能。
     * 侧边菜单不负责切换主页面，因此不调用 showPage()。
     */
    private void setupDrawerNavigation() {

        navigationView.setNavigationItemSelectedListener(item -> {

            int itemId = item.getItemId();

            // 关闭侧边菜单，然后显示相应的辅助功能。
            drawerLayout.closeDrawer(GravityCompat.START);

            if (itemId == R.id.nav_transport) {

                showInformationDialog(
                        R.string.nav_transport,
                        R.string.transport_description);

            } else if (itemId == R.id.nav_language) {

                showInformationDialog(
                        R.string.nav_language,
                        R.string.language_description);

            } else if (itemId == R.id.nav_help) {

                showInformationDialog(
                        R.string.nav_help,
                        R.string.help_description);

            } else if (itemId == R.id.nav_about) {

                showAboutDialog();

            } else {

                return false;
            }

            return true;
        });
    }


    /**
     * 统一处理 Fragment 页面切换。
     *
     * @param itemId 被选中的菜单 ID
     * @return true 表示成功处理该菜单项
     */
    private boolean showPage(int itemId) {

        // 如果当前页面已经显示，不需要重新加载
        if (currentTab == itemId) {

            updateNavigationState(itemId);

            return true;
        }

        // 声明即将显示的 Fragment
        Fragment selectedFragment;

        // 根据导航菜单 ID 选择对应的页面
        if (itemId == R.id.nav_map) {

            selectedFragment = new MapFragment();

        } else if (itemId == R.id.nav_filter) {

            selectedFragment = new FilterFragment();

        } else if (itemId == R.id.nav_favorites) {

            selectedFragment = new FavoritesFragment();

        } else {

            // 未知的菜单选项
            return false;
        }

        // 如果 Activity 的状态已经保存，
        // 避免在不适当的生命周期阶段执行 Fragment 切换
        if (getSupportFragmentManager().isStateSaved()) {
            return false;
        }

        // 将选中的 Fragment 放入主页面容器
        getSupportFragmentManager()
                .beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragment_container, selectedFragment)
                .commit();

        // 记录当前页面
        currentTab = itemId;

        // 同步 Toolbar 和底部导航栏
        updateNavigationState(itemId);

        return true;
    }


    /**
     * 更新顶部标题与底部导航栏的选中状态。
     */
    private void updateNavigationState(int itemId) {

        // 更新底部导航栏选中的项目
        bottomNavigation.getMenu()
                .findItem(itemId)
                .setChecked(true);

        // 根据当前页面更新顶部标题
        if (itemId == R.id.nav_map) {

            toolbar.setTitle(R.string.app_name);

        } else if (itemId == R.id.nav_filter) {

            toolbar.setTitle(R.string.nav_filter);

        } else if (itemId == R.id.nav_favorites) {

            toolbar.setTitle(R.string.nav_favorites);
        }
    }


    /**
     * 通用辅助功能信息对话框。
     * Transport 和 Language 目前为占位说明，Help 显示使用帮助。
     *
     * @param titleResId 标题的字符串资源 ID
     * @param messageResId 正文的字符串资源 ID
     */
    private void showInformationDialog(int titleResId, int messageResId) {

        new MaterialAlertDialogBuilder(this)
                .setTitle(titleResId)
                .setMessage(messageResId)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }


    /**
     * 显示 About 对话框。
     *
     * 这里暂时使用简单的 Material 对话框，
     * 不需要为 About 单独创建 Activity。
     */
    private void showAboutDialog() {

        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.about_title)
                .setMessage(R.string.about_description)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }


    /**
     * 处理 Android 系统返回操作。
     *
     * 如果侧边菜单处于打开状态，
     * 用户按返回键时优先关闭菜单，
     * 而不是退出 App。
     */
    private void setupBackNavigation() {

        // 初始状态为 false：
        // 当侧边菜单未打开时，使用系统默认返回逻辑。
        OnBackPressedCallback drawerBackCallback =
                new OnBackPressedCallback(false) {

                    @Override
                    public void handleOnBackPressed() {

                        drawerLayout.closeDrawer(
                                GravityCompat.START
                        );
                    }
                };

        // 将回调绑定到当前 Activity 的生命周期
        getOnBackPressedDispatcher().addCallback(
                this,
                drawerBackCallback
        );

        // 监听侧边菜单的打开和关闭状态
        drawerLayout.addDrawerListener(
                new DrawerLayout.SimpleDrawerListener() {

                    @Override
                    public void onDrawerOpened(
                            android.view.View drawerView
                    ) {

                        // 菜单打开时，由该回调处理返回键
                        drawerBackCallback.setEnabled(true);
                    }

                    @Override
                    public void onDrawerClosed(
                            android.view.View drawerView
                    ) {

                        // 菜单关闭后，恢复系统默认行为
                        drawerBackCallback.setEnabled(false);
                    }
                }
        );
    }


    /**
     * 保存当前页面状态。
     *
     * 当手机旋转屏幕或者 Activity 被系统重建时，
     * 可以在 onCreate() 中恢复之前选中的页面。
     */
    @Override
    protected void onSaveInstanceState(Bundle outState) {

        outState.putInt(
                STATE_SELECTED_TAB,
                currentTab
        );

        super.onSaveInstanceState(outState);
    }
}