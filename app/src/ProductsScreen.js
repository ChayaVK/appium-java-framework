import React, { useState } from 'react';
import { View, Text, TextInput, FlatList, Pressable } from 'react-native';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';
import { PRODUCTS, formatPrice } from './data';

const SORTS = ['Name (A to Z)', 'Price (low to high)', 'Price (high to low)'];

export default function ProductsScreen({ cart, onAdd, onRemove, onOpen, onCart, onMenu }) {
  const [query, setQuery] = useState('');
  const [sortIndex, setSortIndex] = useState(0);
  const count = cart.reduce((n, i) => n + i.qty, 0);

  let list = PRODUCTS.filter(p => p.name.toLowerCase().includes(query.trim().toLowerCase()));
  if (sortIndex === 0) list = [...list].sort((a, b) => a.name.localeCompare(b.name));
  if (sortIndex === 1) list = [...list].sort((a, b) => a.price - b.price);
  if (sortIndex === 2) list = [...list].sort((a, b) => b.price - a.price);

  const right = (
    <View style={s.row}>
      <Pressable {...tid('cart_button')} accessibilityRole="button" onPress={onCart} style={{ padding: 8 }}>
        <Text style={{ color: C.white, fontSize: 16, fontWeight: '700' }}>Cart</Text>
      </Pressable>
      {count > 0 ? (
        <Text {...tid('cart_badge')} style={{ backgroundColor: C.gold, color: C.navy, fontWeight: '800', borderRadius: 10, paddingHorizontal: 7, overflow: 'hidden' }}>{count}</Text>
      ) : null}
    </View>
  );

  return (
    <View style={s.screen}>
      <Header title="Products" right={right} />
      <View style={{ paddingHorizontal: 16, paddingTop: 12 }}>
        <View style={s.row}>
          <TextInput
            {...tid('search_input')}
            style={[s.input, { flex: 1 }]}
            value={query}
            onChangeText={setQuery}
            placeholder="Search products"
            returnKeyType="done"
            textContentType="none"
            autoComplete="off"
            autoCapitalize="none"
            autoCorrect={false}
          />
          <Pressable {...tid('menu_button')} accessibilityRole="button" onPress={onMenu} style={{ marginLeft: 10, padding: 10, backgroundColor: C.navy, borderRadius: 8 }}>
            <Text style={{ color: C.gold, fontWeight: '700' }}>Menu</Text>
          </Pressable>
        </View>
        <View style={[s.row, { justifyContent: 'space-between', marginTop: 10 }]}>
          <Text {...tid('product_count')} style={{ color: C.muted }}>{list.length === 1 ? 'Showing 1 product' : `Showing ${list.length} products`}</Text>
          <Pressable {...tid('sort_button')} accessibilityRole="button" onPress={() => setSortIndex((sortIndex + 1) % SORTS.length)} style={{ paddingVertical: 6 }}>
            <Text style={{ color: C.navy, fontWeight: '700' }}>Sort</Text>
          </Pressable>
        </View>
        <Text {...tid('sort_label')} style={{ color: C.muted, marginTop: 2 }}>{'Sorted by: ' + SORTS[sortIndex]}</Text>
      </View>

      <FlatList
        {...tid('product_list')}
        data={list}
        keyExtractor={p => String(p.id)}
        contentContainerStyle={{ padding: 16, paddingBottom: 40 }}
        ListEmptyComponent={<Text {...tid('no_results')} style={[s.p, { textAlign: 'center', marginTop: 30 }]}>No products found</Text>}
        renderItem={({ item }) => {
          const inCart = cart.some(c => c.id === item.id);
          return (
            <View style={s.card}>
              <Text {...tid('product_name_' + item.id)} onPress={() => onOpen(item.id)} style={s.h2} accessibilityRole="link">{item.name}</Text>
              <Text style={{ color: C.muted, marginTop: 2 }}>{item.category}</Text>
              <View style={[s.row, { justifyContent: 'space-between', marginTop: 6 }]}>
                <Text {...tid('product_price_' + item.id)} style={{ fontSize: 17, fontWeight: '700', color: C.text }}>{formatPrice(item.price)}</Text>
                {inCart ? (
                  <Button id={'remove_from_cart_' + item.id} label="Remove" kind="secondary" style={{ marginTop: 0, paddingHorizontal: 18, paddingVertical: 9 }} onPress={() => onRemove(item.id)} />
                ) : (
                  <Button id={'add_to_cart_' + item.id} label="Add to cart" style={{ marginTop: 0, paddingHorizontal: 18, paddingVertical: 9 }} onPress={() => onAdd(item.id, 1)} />
                )}
              </View>
            </View>
          );
        }}
      />
    </View>
  );
}
