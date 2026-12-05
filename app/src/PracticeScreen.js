import React, { useEffect, useRef, useState } from 'react';
import { View, Text, TextInput, ScrollView, Platform, ToastAndroid } from 'react-native';
import DateTimePicker from '@react-native-community/datetimepicker';
import ReactNativeBiometrics from 'react-native-biometrics';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';

// Interview practice: a toast, a date picker, an OTP check and a biometric login,
// used by the Appium Java Interview Series tests (interview/ folder).

const TEST_OTP = '111111'; // fixed code for the practice app only
const biometrics = new ReactNativeBiometrics();

function formatDate(d) {
  const months = ['January', 'February', 'March', 'April', 'May', 'June', 'July', 'August', 'September', 'October', 'November', 'December'];
  return d.getDate() + ' ' + months[d.getMonth()] + ' ' + d.getFullYear();
}

export default function PracticeScreen({ onBack }) {
  // ---- Toast ----
  const [cartCount, setCartCount] = useState(0);
  const [banner, setBanner] = useState('');
  const bannerTimer = useRef(null);
  useEffect(() => () => clearTimeout(bannerTimer.current), []);

  function addWithToast() {
    setCartCount(n => n + 1);
    if (Platform.OS === 'android') {
      ToastAndroid.show('Added to cart', ToastAndroid.SHORT);
    } else {
      // iOS has no system toast: the app shows its own banner for a short time
      setBanner('Added to cart');
      clearTimeout(bannerTimer.current);
      bannerTimer.current = setTimeout(() => setBanner(''), 2500);
    }
  }

  // ---- Date picker ----
  const [date, setDate] = useState(null);
  const [showPicker, setShowPicker] = useState(false);
  const [pending, setPending] = useState(new Date());
  // iOS wheels: keep the value the picker opened with, so a re-render never moves the wheels back
  const [pickerStart, setPickerStart] = useState(new Date());

  function onDateChange(event, picked) {
    if (Platform.OS === 'android') {
      setShowPicker(false);
      if (event.type === 'set' && picked) setDate(picked);
    } else if (picked) {
      setPending(picked);
    }
  }

  // ---- OTP ----
  const [otp, setOtp] = useState('');
  const [otpResult, setOtpResult] = useState('');
  function verifyOtp() {
    const code = otp.replace(/\s/g, '');
    setOtpResult(code === TEST_OTP ? 'OTP verified' : 'Wrong code, please try again');
  }

  // ---- Biometric login ----
  const [bioResult, setBioResult] = useState('Not logged in');
  async function biometricLogin() {
    try {
      const { available } = await biometrics.isSensorAvailable();
      if (!available) {
        setBioResult('No biometrics set up on this phone');
        return;
      }
      const { success } = await biometrics.simplePrompt({ promptMessage: 'Log in to QAMadeEasy Shop', cancelButtonText: 'Use password' });
      setBioResult(success ? 'Biometric login successful' : 'Biometric login cancelled');
    } catch (e) {
      setBioResult('Biometric login failed');
    }
  }

  return (
    <View style={s.screen}>
      <Header title="Interview practice" onBack={onBack} />
      {banner ? (
        <View style={{ backgroundColor: C.navy, padding: 12 }}>
          <Text {...tid('toast_banner')} style={{ color: C.white, textAlign: 'center', fontWeight: '700' }}>{banner}</Text>
        </View>
      ) : null}
      <ScrollView {...tid('practice_scroll')} contentContainerStyle={s.body} keyboardShouldPersistTaps="handled">
        <Text style={s.h2}>Toast message</Text>
        <Button id="toast_add_button" label="Add to cart" onPress={addWithToast} />
        <Text {...tid('practice_cart_count')} style={[s.p, { marginTop: 8 }]}>{'Cart: ' + cartCount}</Text>

        <Text style={[s.h2, { marginTop: 24 }]}>Date picker</Text>
        <Button id="pick_date_button" label="Pick a date" kind="secondary" onPress={() => { const d = date || new Date(); setPending(d); setPickerStart(d); setShowPicker(true); }} />
        {showPicker && Platform.OS === 'ios' ? (
          <View {...tid('ios_date_picker')}>
            <DateTimePicker value={pickerStart} mode="date" display="spinner" onChange={onDateChange} themeVariant="light" />
            <Button id="date_done_button" label="Done" onPress={() => { setDate(pending); setShowPicker(false); }} />
          </View>
        ) : null}
        {showPicker && Platform.OS === 'android' ? (
          <DateTimePicker value={pending} mode="date" display="calendar" onChange={onDateChange} />
        ) : null}
        <Text {...tid('selected_date')} style={[s.p, { marginTop: 8 }]}>{date ? formatDate(date) : 'No date selected'}</Text>

        <Text style={[s.h2, { marginTop: 24 }]}>OTP login</Text>
        <Text style={s.label}>One-time code</Text>
        <TextInput {...tid('otp_input')} style={s.input} value={otp} onChangeText={setOtp} keyboardType={Platform.OS === 'ios' ? 'numbers-and-punctuation' : 'number-pad'} maxLength={7} placeholder="Enter the 6-digit code" returnKeyType="done" />
        <Button id="verify_otp_button" label="Verify" onPress={verifyOtp} />
        <Text {...tid('otp_result')} style={[s.p, { marginTop: 8 }]}>{otpResult}</Text>

        <Text style={[s.h2, { marginTop: 24 }]}>Biometric login</Text>
        <Button id="biometric_login_button" label="Log in with fingerprint / Face ID" kind="secondary" onPress={biometricLogin} />
        <Text {...tid('biometric_result')} style={[s.p, { marginTop: 8, marginBottom: 40 }]}>{bioResult}</Text>
      </ScrollView>
    </View>
  );
}
