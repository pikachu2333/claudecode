import 'package:flutter_test/flutter_test.dart';

import 'package:flutter_module/main.dart';

void main() {
  testWidgets('Module home renders', (WidgetTester tester) async {
    await tester.pumpWidget(const MiniTokModuleApp());
    expect(find.text('MiniTok Module (Add-to-App)'), findsOneWidget);

    await tester.tap(find.text('创作'));
    await tester.pumpAndSettle();
    expect(find.text('内容管理（示例）'), findsOneWidget);
  });
}
