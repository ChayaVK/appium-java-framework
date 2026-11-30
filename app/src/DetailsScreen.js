import React, { useState } from 'react';
import { View, Text, ScrollView } from 'react-native';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';
import { PRODUCTS, formatPrice } from './data';

export default function DetailsScreen({ productId, onAdd, onBack }) {
  const p = PRODUCTS.find(x => x.id === productId);
  const [qty, setQty] = useState(1);
  const [added, setAdded] = useState(false);

  return (
    <View style={s.screen}>
      <Header title="Product details" onBack={onBack} />
      <ScrollView contentContainerStyle={s.body}>
        <View style={{ height: 160, backgroundColor: C.navy, borderRadius: 12, alignItems: 'center', justifyContent: 'center' }}>
          <Text style={{ color: C.gold, fontSize: 40, fontWeight: '800' }}>{p.name.slice(0, 1)}</Text>
        </View>
        <Text {...tid('details_name')} style={[s.h1, { marginTop: 16 }]}>{p.name}</Text>
        <Text {...tid('details_price')} style={{ fontSize: 22, fontWeight: '800', color: C.text, marginTop: 6 }}>{formatPrice(p.price)}</Text>
        <Text {...tid('details_description')} style={[s.p, { marginTop: 10 }]}>{p.description}</Text>

        <Text style={s.label}>Quantity</Text>
        <View style={s.row}>
          <Button id="qty_minus" label="−" kind="secondary" style={{ marginTop: 0, width: 52 }} disabled={qty <= 1} onPress={() => setQty(qty - 1)} />
          <Text {...tid('qty_value')} style={{ fontSize: 20, fontWeight: '700', marginHorizontal: 20, color: C.text }}>{qty}</Text>
          <Button id="qty_plus" label="+" kind="secondary" style={{ marginTop: 0, width: 52 }} disabled={qty >= 5} onPress={() => setQty(qty + 1)} />
        </View>
        <Text style={{ color: C.muted, marginTop: 6 }}>Maximum 5 per order</Text>

        <Button id="details_add_to_cart" label="Add to cart" onPress={() => { onAdd(p.id, qty); setAdded(true); }} />
        {added ? <Text {...tid('added_message')} style={s.success}>{`Added ${qty} to cart`}</Text> : null}
      </ScrollView>
    </View>
  );
}
