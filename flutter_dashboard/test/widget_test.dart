// This is a basic Flutter widget test.
//
// To perform an interaction with a widget in your test, use the WidgetTester
// utility in the flutter_test package. For example, you can send tap and scroll
// gestures. You can also use WidgetTester to find child widgets in the widget
// tree, read text, and verify that the values of widget properties are correct.

import 'package:flutter_test/flutter_test.dart';

import 'package:flutter_dashboard/main.dart';

void main() {
  testWidgets('Counter increments smoke test', (WidgetTester tester) async {
    // Build our app and trigger a frame.
    await tester.pumpWidget(const MiniTokDashboardApp());

    // Verify that our dashboard renders.
    expect(find.text('MiniTok Dashboard'), findsOneWidget);

    // Switch tab
    await tester.tap(find.text('创作'));
    await tester.pumpAndSettle();
    expect(find.text('内容管理（示例）'), findsOneWidget);
  });
}
