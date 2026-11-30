import React, { useRef, useState } from 'react';
import { View, Text, Pressable, PanResponder, Animated } from 'react-native';
import { tid } from './ids';
import { s, C, Header } from './ui';

export default function GesturesScreen({ onBack }) {
  const [swipeResult, setSwipeResult] = useState('Swipe the card left or right');
  const [dropResult, setDropResult] = useState('Drag the box into the drop zone');
  const [longResult, setLongResult] = useState('Not long pressed yet');
  const [tapResult, setTapResult] = useState('Not double tapped yet');
  const lastTap = useRef(0);
  const dropZone = useRef(null);
  const zoneRect = useRef(null);

  // Swipe card: moves with the finger and reports the direction on release.
  const swipeX = useRef(new Animated.Value(0)).current;
  const swipe = useRef(PanResponder.create({
    onStartShouldSetPanResponder: () => true,
    onMoveShouldSetPanResponder: (_, g) => Math.abs(g.dx) > 5,
    onPanResponderTerminationRequest: () => false,
    onPanResponderMove: (_, g) => swipeX.setValue(g.dx),
    onPanResponderRelease: (_, g) => {
      if (g.dx <= -60) setSwipeResult('Swiped left');
      else if (g.dx >= 60) setSwipeResult('Swiped right');
      else setSwipeResult('Swipe was too short');
      Animated.spring(swipeX, { toValue: 0, useNativeDriver: false }).start();
    },
  })).current;

  // Drag box: dropped inside the zone if the finger is released over it.
  const drag = useRef(new Animated.ValueXY()).current;
  const dragger = useRef(PanResponder.create({
    onStartShouldSetPanResponder: () => true,
    onMoveShouldSetPanResponder: () => true,
    onPanResponderTerminationRequest: () => false,
    onPanResponderMove: Animated.event([null, { dx: drag.x, dy: drag.y }], { useNativeDriver: false }),
    onPanResponderRelease: (e, g) => {
      const z = zoneRect.current;
      const x = g.moveX, y = g.moveY;
      if (z && x >= z.x && x <= z.x + z.w && y >= z.y && y <= z.y + z.h) {
        setDropResult('Dropped in the zone');
      } else {
        setDropResult('Missed the drop zone');
      }
      Animated.spring(drag, { toValue: { x: 0, y: 0 }, useNativeDriver: false }).start();
    },
  })).current;

  function measureZone() {
    if (dropZone.current) {
      dropZone.current.measure((fx, fy, w, h, px, py) => { zoneRect.current = { x: px, y: py, w, h }; });
    }
  }

  function onTap() {
    const now = Date.now();
    if (now - lastTap.current < 450) { setTapResult('Double tapped'); lastTap.current = 0; }
    else { lastTap.current = now; setTapResult('Tapped once'); }
  }

  return (
    <View style={s.screen}>
      <Header title="Gestures playground" onBack={onBack} />
      <View style={[s.body, { flex: 1 }]}>
        <Text style={s.label}>Swipe</Text>
        <Animated.View {...tid('swipe_card')} {...swipe.panHandlers} style={[s.card, { height: 80, justifyContent: 'center', alignItems: 'center', backgroundColor: C.navy, transform: [{ translateX: swipeX }] }]}>
          <Text style={{ color: C.gold, fontWeight: '700', fontSize: 16 }}>Swipe me</Text>
        </Animated.View>
        <Text {...tid('swipe_result')} style={{ color: C.muted }}>{swipeResult}</Text>

        <Text style={s.label}>Drag and drop</Text>
        <View style={[s.row, { justifyContent: 'space-between', alignItems: 'flex-start' }]}>
          <Animated.View {...tid('drag_item')} {...dragger.panHandlers} style={{ width: 90, height: 90, borderRadius: 10, backgroundColor: C.gold, alignItems: 'center', justifyContent: 'center', zIndex: 10, elevation: 10, transform: drag.getTranslateTransform() }}>
            <Text style={{ color: C.navy, fontWeight: '800' }}>Drag me</Text>
          </Animated.View>
          <View ref={dropZone} onLayout={() => setTimeout(measureZone, 200)} {...tid('drop_zone')} style={{ width: 150, height: 150, borderWidth: 2, borderStyle: 'dashed', borderColor: C.navy, borderRadius: 10, alignItems: 'center', justifyContent: 'center' }}>
            <Text style={{ color: C.navy, fontWeight: '700' }}>Drop here</Text>
          </View>
        </View>
        <Text {...tid('drop_result')} style={{ color: C.muted, marginTop: 6 }}>{dropResult}</Text>

        <Text style={s.label}>Long press and double tap</Text>
        <View style={s.row}>
          <Pressable {...tid('long_press_button')} accessibilityRole="button" delayLongPress={800} onLongPress={() => setLongResult('Long pressed')} style={[s.card, { flex: 1, marginRight: 8, alignItems: 'center', marginBottom: 0 }]}>
            <Text style={s.h2}>Hold me</Text>
          </Pressable>
          <Pressable {...tid('double_tap_button')} accessibilityRole="button" onPress={onTap} style={[s.card, { flex: 1, marginLeft: 8, alignItems: 'center', marginBottom: 0 }]}>
            <Text style={s.h2}>Tap twice</Text>
          </Pressable>
        </View>
        <Text {...tid('long_press_result')} style={{ color: C.muted, marginTop: 6 }}>{longResult}</Text>
        <Text {...tid('double_tap_result')} style={{ color: C.muted, marginTop: 2 }}>{tapResult}</Text>
      </View>
    </View>
  );
}
