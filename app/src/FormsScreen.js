import React, { useState } from 'react';
import { View, Text, TextInput, ScrollView, Switch, Pressable, Modal, ActivityIndicator } from 'react-native';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';

const CITIES = ['Bengaluru', 'Chennai', 'Hyderabad', 'Mumbai', 'Pune'];

export default function FormsScreen({ onBack }) {
  const [text, setText] = useState('');
  const [notifications, setNotifications] = useState(false);
  const [terms, setTerms] = useState(false);
  const [city, setCity] = useState('');
  const [open, setOpen] = useState(false);
  const [result, setResult] = useState('');
  const [loading, setLoading] = useState(false);
  const [loaded, setLoaded] = useState(false);

  function submit() {
    setResult(`Submitted: name=${text || '-'}, notifications=${notifications ? 'on' : 'off'}, terms=${terms ? 'accepted' : 'not accepted'}, city=${city || '-'}`);
  }

  function loadData() {
    setLoaded(false);
    setLoading(true);
    setTimeout(() => { setLoading(false); setLoaded(true); }, 3000);
  }

  return (
    <View style={s.screen}>
      <Header title="Forms playground" onBack={onBack} />
      <ScrollView contentContainerStyle={[s.body, { paddingBottom: 60 }]} keyboardShouldPersistTaps="handled">
        <Text style={s.label}>Your name</Text>
        <TextInput {...tid('form_text_input')} style={s.input} value={text} onChangeText={setText} placeholder="Type your name" autoCorrect={false} returnKeyType="done" textContentType="none" autoComplete="off" />
        <Text {...tid('typed_text')} style={{ color: C.muted, marginTop: 4 }}>{'You typed: ' + text}</Text>

        <View style={[s.row, { justifyContent: 'space-between', marginTop: 16 }]}>
          <Text style={s.p}>Notifications</Text>
          <Switch {...tid('notifications_switch')} value={notifications} onValueChange={setNotifications} />
        </View>
        <Text {...tid('notifications_status')} style={{ color: C.muted }}>{'Notifications are ' + (notifications ? 'on' : 'off')}</Text>

        <Pressable {...tid('terms_checkbox')} accessibilityRole="checkbox" accessibilityState={{ checked: terms }} onPress={() => setTerms(!terms)} style={[s.row, { marginTop: 16 }]}>
          <View style={{ width: 24, height: 24, borderWidth: 2, borderColor: C.navy, borderRadius: 4, alignItems: 'center', justifyContent: 'center', backgroundColor: terms ? C.navy : C.white }}>
            {terms ? <Text style={{ color: C.white, fontWeight: '800' }}>✓</Text> : null}
          </View>
          <Text style={[s.p, { marginLeft: 10 }]}>I accept the terms</Text>
        </Pressable>
        <Text {...tid('terms_status')} style={{ color: C.muted, marginTop: 4 }}>{terms ? 'Terms accepted' : 'Terms not accepted'}</Text>

        <Text style={s.label}>City</Text>
        <Pressable {...tid('city_dropdown')} accessibilityRole="button" onPress={() => setOpen(true)} style={[s.input, { justifyContent: 'center' }]}>
          <Text style={{ fontSize: 16, color: city ? C.text : C.muted }}>{city || 'Select a city'}</Text>
        </Pressable>
        <Text {...tid('selected_city')} style={{ color: C.muted, marginTop: 4 }}>{'Selected city: ' + (city || 'None')}</Text>

        <Modal visible={open} transparent animationType="fade" onRequestClose={() => setOpen(false)}>
          <View style={{ flex: 1, backgroundColor: 'rgba(0,0,0,0.4)', justifyContent: 'center', padding: 32 }}>
            <View style={[s.card, { padding: 8 }]}>
              <Text style={[s.h2, { padding: 8 }]}>Choose a city</Text>
              {CITIES.map(c => (
                <Pressable key={c} {...tid('city_option_' + c)} accessibilityRole="button" onPress={() => { setCity(c); setOpen(false); }} style={{ padding: 14, borderTopWidth: 1, borderTopColor: C.line }}>
                  <Text style={s.p}>{c}</Text>
                </Pressable>
              ))}
            </View>
          </View>
        </Modal>

        <Button id="submit_form_button" label="Submit" onPress={submit} />
        {result ? <Text {...tid('form_result')} style={s.success}>{result}</Text> : null}

        <View style={[s.card, { marginTop: 24 }]}>
          <Text style={s.h2}>Waiting practice</Text>
          <Text style={[s.p, { marginTop: 4 }]}>The message appears 3 seconds after you tap the button.</Text>
          <Button id="load_data_button" label="Load data" kind="secondary" onPress={loadData} />
          {loading ? <ActivityIndicator {...tid('loading_indicator')} style={{ marginTop: 12 }} color={C.navy} /> : null}
          {loaded ? <Text {...tid('loaded_message')} style={s.success}>Data loaded successfully</Text> : null}
        </View>
      </ScrollView>
    </View>
  );
}
