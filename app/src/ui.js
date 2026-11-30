import React from 'react';
import { View, Text, Pressable, StyleSheet } from 'react-native';
import { tid } from './ids';

export const C = {
  navy: '#16223a',
  gold: '#c9a24a',
  cream: '#fbf8f0',
  line: '#e1d6b8',
  text: '#1f2a44',
  muted: '#5b6475',
  red: '#b3261e',
  green: '#2f7a4d',
  white: '#ffffff',
};

// Top bar used on every screen. "back_button" appears when onBack is given.
export function Header({ title, onBack, right }) {
  return (
    <View style={s.header}>
      {onBack ? (
        <Pressable {...tid('back_button')} onPress={onBack} style={s.headerBtn} accessibilityRole="button">
          <Text style={s.headerBtnText}>‹ Back</Text>
        </Pressable>
      ) : (
        <View style={s.headerBtn} />
      )}
      <Text {...tid('screen_title')} style={s.headerTitle} numberOfLines={1}>{title}</Text>
      <View style={s.headerRight}>{right}</View>
    </View>
  );
}

export function Button({ id, label, onPress, kind = 'primary', disabled = false, style }) {
  return (
    <Pressable
      {...tid(id)}
      accessibilityRole="button"
      accessibilityState={{ disabled }}
      disabled={disabled}
      onPress={onPress}
      style={[s.btn, kind === 'secondary' && s.btnSecondary, kind === 'danger' && s.btnDanger, disabled && s.btnDisabled, style]}
    >
      <Text style={[s.btnText, kind === 'secondary' && s.btnTextSecondary]}>{label}</Text>
    </Pressable>
  );
}

export const s = StyleSheet.create({
  screen: { flex: 1, backgroundColor: C.cream },
  header: { height: 56, backgroundColor: C.navy, flexDirection: 'row', alignItems: 'center', paddingHorizontal: 8 },
  headerBtn: { minWidth: 72, paddingVertical: 8, paddingHorizontal: 6 },
  headerBtnText: { color: C.gold, fontSize: 16, fontWeight: '700' },
  headerTitle: { flex: 1, color: C.white, fontSize: 18, fontWeight: '700', textAlign: 'center' },
  headerRight: { minWidth: 72, alignItems: 'flex-end', flexDirection: 'row', justifyContent: 'flex-end' },
  body: { padding: 16 },
  label: { color: C.muted, fontSize: 13, marginTop: 12, marginBottom: 4, fontWeight: '600' },
  input: { backgroundColor: C.white, borderWidth: 1, borderColor: C.line, borderRadius: 8, paddingHorizontal: 12, paddingVertical: 10, fontSize: 16, color: C.text },
  btn: { backgroundColor: C.navy, borderRadius: 8, paddingVertical: 13, alignItems: 'center', marginTop: 16 },
  btnSecondary: { backgroundColor: C.white, borderWidth: 1.5, borderColor: C.navy },
  btnDanger: { backgroundColor: C.red },
  btnDisabled: { opacity: 0.45 },
  btnText: { color: C.white, fontSize: 16, fontWeight: '700' },
  btnTextSecondary: { color: C.navy },
  card: { backgroundColor: C.white, borderWidth: 1, borderColor: C.line, borderRadius: 10, padding: 14, marginBottom: 12 },
  h1: { fontSize: 24, fontWeight: '800', color: C.navy },
  h2: { fontSize: 18, fontWeight: '700', color: C.navy },
  p: { fontSize: 15, color: C.text, lineHeight: 21 },
  error: { color: C.red, fontSize: 14, marginTop: 10, fontWeight: '600' },
  success: { color: C.green, fontSize: 15, marginTop: 10, fontWeight: '700' },
  row: { flexDirection: 'row', alignItems: 'center' },
});
