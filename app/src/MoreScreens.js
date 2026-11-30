import React, { useState } from 'react';
import { View, Text, ScrollView, Alert } from 'react-native';
import { WebView } from 'react-native-webview';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';

// ---------- Long list: 50 rows, for scrolling practice ----------
export function LongListScreen({ onBack }) {
  const rows = Array.from({ length: 50 }, (_, i) => i + 1);
  return (
    <View style={s.screen}>
      <Header title="Long list" onBack={onBack} />
      <ScrollView {...tid('long_list')} contentContainerStyle={s.body}>
        {rows.map(n => (
          <View key={n} style={[s.card, { marginBottom: 8, paddingVertical: 12 }]}>
            <Text {...tid('list_item_' + n)} style={s.p}>{'Item ' + n}</Text>
          </View>
        ))}
        <Text {...tid('end_of_list')} style={[s.success, { textAlign: 'center', marginBottom: 30 }]}>You reached the end of the list</Text>
      </ScrollView>
    </View>
  );
}

// ---------- Alerts: native alert dialogs ----------
export function AlertsScreen({ onBack }) {
  const [result, setResult] = useState('No alert shown yet');

  function simple() {
    Alert.alert('Hello', 'This is a simple alert', [{ text: 'OK', onPress: () => setResult('Simple alert closed') }], { cancelable: false });
  }

  function confirm() {
    Alert.alert('Delete item', 'Do you want to delete this item?', [
      { text: 'Cancel', style: 'cancel', onPress: () => setResult('Delete cancelled') },
      { text: 'Delete', style: 'destructive', onPress: () => setResult('Item deleted') },
    ], { cancelable: false });
  }

  return (
    <View style={s.screen}>
      <Header title="Alerts" onBack={onBack} />
      <View style={s.body}>
        <Button id="simple_alert_button" label="Show simple alert" onPress={simple} />
        <Button id="confirm_alert_button" label="Show confirm alert" kind="secondary" onPress={confirm} />
        <Text {...tid('alert_result')} style={[s.success, { marginTop: 20 }]}>{result}</Text>
      </View>
    </View>
  );
}

// ---------- Web view: a small web page inside the native app ----------
const PAGE = `<!DOCTYPE html>
<html><head><meta name="viewport" content="width=device-width, initial-scale=1">
<title>QAMadeEasy Web View</title>
<style>
body{font-family:-apple-system,Roboto,sans-serif;background:#fbf8f0;color:#1f2a44;padding:16px}
h1{color:#16223a;font-size:22px}
input{font-size:16px;padding:10px;width:90%;border:1px solid #e1d6b8;border-radius:8px}
button{font-size:16px;padding:10px 18px;margin-top:12px;background:#16223a;color:#fff;border:0;border-radius:8px}
#greeting{margin-top:14px;font-weight:bold;color:#2f7a4d}
</style></head>
<body>
<h1 id="web-title">Welcome to the web view</h1>
<p>This part of the screen is a web page.</p>
<label for="web-name">Your name</label><br>
<input id="web-name" type="text" placeholder="Type your name">
<br><button id="greet-button" onclick="document.getElementById('greeting').textContent='Hello, ' + (document.getElementById('web-name').value || 'guest') + '!'">Greet me</button>
<p id="greeting"></p>
</body></html>`;

export function WebViewScreen({ onBack }) {
  return (
    <View style={s.screen}>
      <Header title="Web view" onBack={onBack} />
      <Text {...tid('webview_native_label')} style={{ padding: 12, color: C.muted }}>Native text above the web view</Text>
      <WebView
        {...tid('webview')}
        style={{ flex: 1 }}
        originWhitelist={['*']}
        source={{ html: PAGE }}
        webviewDebuggingEnabled={true}
        javaScriptEnabled={true}
      />
    </View>
  );
}
