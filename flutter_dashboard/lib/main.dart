import 'package:flutter/material.dart';

void main() {
  runApp(const MiniTokDashboardApp());
}

class MiniTokDashboardApp extends StatelessWidget {
  const MiniTokDashboardApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'MiniTok Dashboard',
      theme: ThemeData(
        useMaterial3: true,
        colorScheme: ColorScheme.fromSeed(seedColor: const Color(0xFF111827)),
      ),
      home: const DashboardHome(),
    );
  }
}

class DashboardHome extends StatefulWidget {
  const DashboardHome({super.key});

  @override
  State<DashboardHome> createState() => _DashboardHomeState();
}

class _DashboardHomeState extends State<DashboardHome> {
  int _tab = 0;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('MiniTok Dashboard')),
      body: IndexedStack(
        index: _tab,
        children: const [
          OverviewTab(),
          CreatorTab(),
        ],
      ),
      bottomNavigationBar: NavigationBar(
        selectedIndex: _tab,
        onDestinationSelected: (i) => setState(() => _tab = i),
        destinations: const [
          NavigationDestination(
            icon: Icon(Icons.insights_outlined),
            selectedIcon: Icon(Icons.insights),
            label: '看板',
          ),
          NavigationDestination(
            icon: Icon(Icons.video_library_outlined),
            selectedIcon: Icon(Icons.video_library),
            label: '创作',
          ),
        ],
      ),
    );
  }
}

class OverviewTab extends StatelessWidget {
  const OverviewTab({super.key});

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);
    final colorScheme = theme.colorScheme;

    return ListView(
      padding: const EdgeInsets.all(16),
      children: [
        Text('今日核心指标', style: theme.textTheme.titleLarge),
        const SizedBox(height: 12),
        Row(
          children: const [
            _MetricCard(title: '播放量', value: '12.4w', delta: '+8%'),
            SizedBox(width: 12),
            _MetricCard(title: '点赞', value: '3,281', delta: '+3%'),
          ],
        ),
        const SizedBox(height: 12),
        Row(
          children: const [
            _MetricCard(title: '评论', value: '412', delta: '+5%'),
            SizedBox(width: 12),
            _MetricCard(title: '收藏', value: '890', delta: '+2%'),
          ],
        ),
        const SizedBox(height: 24),
        Text('最近作品', style: theme.textTheme.titleLarge),
        const SizedBox(height: 12),
        const _WorkItem(title: '3 分钟理解 Compose 状态管理', score: 73),
        const _WorkItem(title: '协程 + Flow：面试常问点', score: 69),
        const _WorkItem(title: '推荐打分公式：做一个猜你喜欢', score: 62),
        const SizedBox(height: 24),
        Container(
          padding: const EdgeInsets.all(14),
          decoration: BoxDecoration(
            color: colorScheme.primaryContainer,
            borderRadius: BorderRadius.circular(18),
          ),
          child: Text(
            '这个 Flutter 子项目用于在面试中展示：\n'
            '1) 你能写 Material3 风格的多页面 App\n'
            '2) 你理解状态与组件拆分\n'
            '3) 你能与 Android 主项目形成“跨端组合展示”\n\n'
            '下一步建议：接入真实 API 或本地缓存（Hive/Sqflite）。',
            style: theme.textTheme.bodyMedium?.copyWith(
              color: colorScheme.onPrimaryContainer,
            ),
          ),
        ),
      ],
    );
  }
}

class CreatorTab extends StatelessWidget {
  const CreatorTab({super.key});

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);

    return ListView(
      padding: const EdgeInsets.all(16),
      children: [
        Text('内容管理（示例）', style: theme.textTheme.titleLarge),
        const SizedBox(height: 12),
        const _CreatorActionCard(
          title: '发布新作品',
          subtitle: '填写标题/选择分类/上传封面（可先做本地暂存）',
          icon: Icons.upload,
        ),
        const SizedBox(height: 12),
        const _CreatorActionCard(
          title: '草稿箱',
          subtitle: '保存未发布内容，支持继续编辑',
          icon: Icons.drafts_outlined,
        ),
        const SizedBox(height: 12),
        const _CreatorActionCard(
          title: '作品列表',
          subtitle: '下拉刷新、分页加载（后续扩展）',
          icon: Icons.list_alt,
        ),
      ],
    );
  }
}

class _MetricCard extends StatelessWidget {
  const _MetricCard({
    required this.title,
    required this.value,
    required this.delta,
  });

  final String title;
  final String value;
  final String delta;

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);
    return Expanded(
      child: Card(
        child: Padding(
          padding: const EdgeInsets.all(14),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Text(title, style: theme.textTheme.labelLarge),
              const SizedBox(height: 8),
              Text(value, style: theme.textTheme.headlineSmall),
              const SizedBox(height: 6),
              Text(delta, style: theme.textTheme.labelMedium),
            ],
          ),
        ),
      ),
    );
  }
}

class _WorkItem extends StatelessWidget {
  const _WorkItem({required this.title, required this.score});

  final String title;
  final int score;

  @override
  Widget build(BuildContext context) {
    return Card(
      child: ListTile(
        leading: const Icon(Icons.play_circle_outline),
        title: Text(title, maxLines: 1, overflow: TextOverflow.ellipsis),
        subtitle: Text('推荐分 $score'),
        trailing: IconButton(
          onPressed: () {},
          icon: const Icon(Icons.chevron_right),
          tooltip: '详情（待实现）',
        ),
      ),
    );
  }
}

class _CreatorActionCard extends StatelessWidget {
  const _CreatorActionCard({
    required this.title,
    required this.subtitle,
    required this.icon,
  });

  final String title;
  final String subtitle;
  final IconData icon;

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);
    return Card(
      child: ListTile(
        leading: Icon(icon),
        title: Text(title, style: theme.textTheme.titleMedium),
        subtitle: Text(subtitle),
        onTap: () {},
      ),
    );
  }
}
