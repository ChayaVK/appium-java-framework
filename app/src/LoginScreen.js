import React, { useState } from 'react';
import { View, Text, TextInput, ScrollView, Pressable } from 'react-native';
import { tid } from './ids';
import { s, C, Button } from './ui';
import { USERS } from './data';

export default function LoginScreen({ onLogin }) {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [showPassword, setShowPassword] = useState(false);
  const [error, setError] = useState('');

  function submit() {
    const u = username.trim();
    if (!u && !password) return setError('Username and password are required');
    if (!u) return setError('Username is required');
    if (!password) return setError('Password is required');
    const user = USERS[u];
    if (!user || user.password !== password) return setError('Invalid username or password');
    if (user.locked) return setError('This account is locked. Please contact support');
    setError('');
    onLogin({ username: u, name: user.name });
  }

  return (
    <ScrollView style={s.screen} contentContainerStyle={{ padding: 24, paddingTop: 64 }} keyboardShouldPersistTaps="handled">
      <Text {...tid('login_title')} style={[s.h1, { textAlign: 'center' }]}>QAMadeEasy Shop</Text>
      <Text style={[s.p, { textAlign: 'center', color: C.muted, marginTop: 6 }]}>Sign in to continue</Text>

      <Text style={s.label}>Username</Text>
      <TextInput
        {...tid('username_input')}
        style={s.input}
        value={username}
        onChangeText={setUsername}
        placeholder="Enter username"
        returnKeyType="done"
        textContentType="none"
        autoComplete="off"
        autoCapitalize="none"
        autoCorrect={false}
      />

      <Text style={s.label}>Password</Text>
      <TextInput
        {...tid('password_input')}
        style={s.input}
        value={password}
        onChangeText={setPassword}
        placeholder="Enter password"
        secureTextEntry={!showPassword}
        returnKeyType="done"
        textContentType="none"
        autoComplete="off"
        autoCapitalize="none"
        autoCorrect={false}
      />
      <Pressable {...tid('show_password_toggle')} accessibilityRole="button" onPress={() => setShowPassword(!showPassword)} style={{ paddingVertical: 8 }}>
        <Text style={{ color: C.navy, fontWeight: '600' }}>{showPassword ? 'Hide password' : 'Show password'}</Text>
      </Pressable>
      <Text {...tid('password_visibility')} style={{ color: C.muted }}>{showPassword ? 'Password is visible' : 'Password is hidden'}</Text>

      <Button id="login_button" label="Login" onPress={submit} />
      {error ? <Text {...tid('login_error')} style={s.error}>{error}</Text> : null}

      <View style={[s.card, { marginTop: 28 }]}>
        <Text style={s.h2}>Practice accounts</Text>
        <Text style={[s.p, { marginTop: 6 }]}>qauser / Pass@123 (works)</Text>
        <Text style={s.p}>lockeduser / Pass@123 (locked)</Text>
      </View>
    </ScrollView>
  );
}
