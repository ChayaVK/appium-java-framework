import React from 'react';
import { View, Text, ScrollView } from 'react-native';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';

const ITEMS = [
  { id: 'menu_forms', label: 'Forms playground', go: 'forms' },
  { id: 'menu_gestures', label: 'Gestures playground', go: 'gestures' },
  { id: 'menu_long_list', label: 'Long list', go: 'longlist' },
  { id: 'menu_alerts', label: 'Alerts', go: 'alerts' },
  { id: 'menu_webview', label: 'Web view', go: 'webview' },
  { id: 'menu_practice', label: 'Interview practice', go: 'practice' },
  { id: 'menu_about', label: 'About', go: 'about' },
];

export default function MenuScreen({ user, onGo, onLogout, onBack }) {
  return (
    <View style={s.screen}>
      <Header title="Menu" onBack={onBack} />
      <ScrollView contentContainerStyle={s.body}>
        <Text {...tid('welcome_text')} style={[s.h2, { marginBottom: 8 }]}>{'Hello, ' + user.name}</Text>
        {ITEMS.map(i => (
          <Button key={i.id} id={i.id} label={i.label} kind="secondary" onPress={() => onGo(i.go)} style={{ marginTop: 10 }} />
        ))}
        <Button id="logout_button" label="Logout" kind="danger" onPress={onLogout} style={{ marginTop: 24 }} />
      </ScrollView>
    </View>
  );
}

export function AboutScreen({ onBack }) {
  return (
    <View style={s.screen}>
      <Header title="About" onBack={onBack} />
      <View style={s.body}>
        <Text style={s.h1}>QAMadeEasy Shop</Text>
        <Text {...tid('app_version')} style={[s.p, { marginTop: 8 }]}>Version 1.0.0</Text>
        <Text style={[s.p, { marginTop: 12, color: C.muted }]}>A practice app for learning mobile test automation with Appium. All data stays on your device.</Text>
      </View>
    </View>
  );
}
