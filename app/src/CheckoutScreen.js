import React, { useState } from 'react';
import { View, Text, TextInput, ScrollView, Pressable, Platform } from 'react-native';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';
import { formatPrice } from './data';
import { totals } from './CartScreen';

// iOS number pads have no Return key, so iOS uses a keyboard that has one.
const NUM_KB = Platform.OS === 'ios' ? 'numbers-and-punctuation' : 'number-pad';

const PAYMENTS = [
  { key: 'card', label: 'Card' },
  { key: 'upi', label: 'UPI' },
  { key: 'cod', label: 'Cash on delivery' },
];

export default function CheckoutScreen({ cart, onPlaceOrder, onBack }) {
  const [name, setName] = useState('');
  const [phone, setPhone] = useState('');
  const [address, setAddress] = useState('');
  const [pincode, setPincode] = useState('');
  const [payment, setPayment] = useState('');
  const [errors, setErrors] = useState({});
  const t = totals(cart);
  const codFee = payment === 'cod' ? 30 : 0;

  function place() {
    const e = {};
    if (!name.trim()) e.name = 'Full name is required';
    if (!/^[6-9][0-9]{9}$/.test(phone)) e.phone = 'Enter a valid 10-digit mobile number';
    if (address.trim().length < 10) e.address = 'Address must be at least 10 characters';
    if (!/^[1-9][0-9]{5}$/.test(pincode)) e.pincode = 'Enter a valid 6-digit pincode';
    if (!payment) e.payment = 'Select a payment method';
    setErrors(e);
    if (Object.keys(e).length === 0) onPlaceOrder({ name: name.trim(), payment, total: t.total + codFee });
  }

  function field(id, label, value, setValue, props = {}) {
    const key = id.replace('_input', '');
    return (
      <View>
        <Text style={s.label}>{label}</Text>
        <TextInput {...tid(id)} style={s.input} value={value} onChangeText={setValue} autoCorrect={false} returnKeyType="done" textContentType="none" autoComplete="off" {...props} />
        {errors[key] ? <Text {...tid(key + '_error')} style={[s.error, { marginTop: 4 }]}>{errors[key]}</Text> : null}
      </View>
    );
  }

  return (
    <View style={s.screen}>
      <Header title="Checkout" onBack={onBack} />
      <ScrollView {...tid('checkout_scroll')} contentContainerStyle={[s.body, { paddingBottom: 60 }]} keyboardShouldPersistTaps="handled">
        {field('name_input', 'Full name', name, setName, { placeholder: 'Enter your full name' })}
        {field('phone_input', 'Mobile number', phone, setPhone, { placeholder: '10-digit mobile number', keyboardType: NUM_KB, maxLength: 10 })}
        {field('address_input', 'Address', address, setAddress, { placeholder: 'House, street, city' })}
        {field('pincode_input', 'Pincode', pincode, setPincode, { placeholder: '6-digit pincode', keyboardType: NUM_KB, maxLength: 6 })}

        <Text style={s.label}>Payment method</Text>
        {PAYMENTS.map(p => (
          <Pressable
            key={p.key}
            {...tid('payment_' + p.key)}
            accessibilityRole="radio"
            accessibilityState={{ selected: payment === p.key }}
            onPress={() => setPayment(p.key)}
            style={[s.card, { marginBottom: 8, flexDirection: 'row', alignItems: 'center', borderColor: payment === p.key ? C.navy : C.line, borderWidth: payment === p.key ? 2 : 1 }]}
          >
            <Text style={{ fontSize: 18, marginRight: 10, color: C.navy }}>{payment === p.key ? '●' : '○'}</Text>
            <Text style={s.p}>{p.label}</Text>
          </Pressable>
        ))}
        {errors.payment ? <Text {...tid('payment_error')} style={[s.error, { marginTop: 0 }]}>{errors.payment}</Text> : null}
        <Text {...tid('selected_payment')} style={{ color: C.muted }}>{'Selected payment: ' + (PAYMENTS.find(p => p.key === payment) || { label: 'None' }).label}</Text>

        <View style={[s.card, { marginTop: 14 }]}>
          <View style={[s.row, { justifyContent: 'space-between' }]}>
            <Text style={s.p}>Items total</Text>
            <Text {...tid('checkout_items_total')} style={s.p}>{formatPrice(t.total)}</Text>
          </View>
          <View style={[s.row, { justifyContent: 'space-between', marginTop: 6 }]}>
            <Text style={s.p}>Cash on delivery fee</Text>
            <Text {...tid('checkout_cod_fee')} style={s.p}>{formatPrice(codFee)}</Text>
          </View>
          <View style={[s.row, { justifyContent: 'space-between', marginTop: 10, borderTopWidth: 1, borderTopColor: C.line, paddingTop: 10 }]}>
            <Text style={s.h2}>To pay</Text>
            <Text {...tid('checkout_to_pay')} style={s.h2}>{formatPrice(t.total + codFee)}</Text>
          </View>
        </View>

        <Button id="place_order_button" label="Place order" onPress={place} />
      </ScrollView>
    </View>
  );
}
