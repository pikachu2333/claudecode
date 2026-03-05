import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main() {
  runApp(const MiniTokModuleApp());
}

/// Flutter module 的 UI 入口（用于 Add-to-App）
class MiniTokModuleApp extends StatelessWidget {
  const MiniTokModuleApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'MiniTok Module',
      theme: ThemeData(
        useMaterial3: true,
        colorScheme: ColorScheme.fromSeed(seedColor: const Color(0xFF111827)),
      ),
      home: const ModuleHome(),
    );
  }
}

class ModuleHome extends StatefulWidget {
  const ModuleHome({super.key});

  @override
  State<ModuleHome> createState() => _ModuleHomeState();
}

class _ModuleHomeState extends State<ModuleHome> {
  int _tab = 0;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('MiniTok Module (Add-to-App)')),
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
    return ListView(
      padding: const EdgeInsets.all(16),
      children: [
        Text('宿主信息（MethodChannel）', style: theme.textTheme.titleLarge),
        const SizedBox(height: 12),
        const HostInfoCard(),
        const SizedBox(height: 24),
        Text('今日核心指标（示例）', style: theme.textTheme.titleLarge),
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
        Text('说明', style: theme.textTheme.titleLarge),
        const SizedBox(height: 12),
        const _NoteCard(),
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

class HostInfoCard extends StatefulWidget {
  const HostInfoCard({super.key});

  @override
  State<HostInfoCard> createState() => _HostInfoCardState();
}

class _HostInfoCardState extends State<HostInfoCard> {
  static const _channel = MethodChannel('minitok/host');

  Map<Object?, Object?>? _info;
  String? _error;

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    try {
      final result = await _channel.invokeMethod<Map<Object?, Object?>>(
        'getHostInfo',
      );
      if (!mounted) return;
      setState(() {
        _info = result;
        _error = null;
      });
    } catch (e) {
      if (!mounted) return;
      setState(() {
        _info = null;
        _error = e.toString();
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);

    return Card(
      child: Padding(
        padding: const EdgeInsets.all(14),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Row(
              children: [
                Text('Host Info', style: theme.textTheme.titleMedium),
                const Spacer(),
                IconButton(
                  onPressed: _load,
                  icon: const Icon(Icons.refresh),
                  tooltip: '刷新',
                ),
              ],
            ),
            const SizedBox(height: 8),
            if (_error != null)
              Text(
                _error!,
                style: theme.textTheme.bodyMedium?.copyWith(
                  color: theme.colorScheme.error,
                ),
              )
            else if (_info == null)
              const Text('Loading...')
            else
              _KeyValueTable(info: _info!),
          ],
        ),
      ),
    );
  }
}

class _KeyValueTable extends StatelessWidget {
  const _KeyValueTable({required this.info});

  final Map<Object?, Object?> info;

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);

    Widget row(String k, Object? v) {
      return Padding(
        padding: const EdgeInsets.only(bottom: 6),
        child: Row(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            SizedBox(
              width: 110,
              child: Text(k, style: theme.textTheme.labelLarge),
            ),
            Expanded(
              child: Text(
                (v ?? '').toString(),
                style: theme.textTheme.bodyMedium,
              ),
            ),
          ],
        ),
      );
    }

    return Column(
      children: [
        row('packageName', info['packageName']),
        row('versionName', info['versionName']),
        row('versionCode', info['versionCode']),
        row('sdkInt', info['sdkInt']),
        row('device', info['device']),
        row('abi', info['abi']),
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

class _NoteCard extends StatelessWidget {
  const _NoteCard();

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);
    final cs = theme.colorScheme;

    return Container(
      padding: const EdgeInsets.all(14),
      decoration: BoxDecoration(
        color: cs.primaryContainer,
        borderRadius: BorderRadius.circular(18),
      ),
      child: Text(
        '这个页面来自 Flutter module，通过 Add-to-App 嵌入到 Android 宿主 App。\n\n'
        '演示点：\n'
        '- Flutter 模块 UI 组件化拆分\n'
        '- Android ↔ Flutter 通过 MethodChannel 通信\n'
        '- 可作为“创作端/运营看板”模块，和 Android 主业务（推荐 Feed）形成组合展示',
        style: theme.textTheme.bodyMedium?.copyWith(color: cs.onPrimaryContainer),
      ),
    );
  }
}
