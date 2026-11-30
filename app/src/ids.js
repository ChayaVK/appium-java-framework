import { Platform } from 'react-native';

// One helper gives every element the same automation ID on both platforms.
// Android: the ID becomes the element's content-desc (Appium "accessibility id").
// iOS: the ID becomes the element's accessibilityIdentifier (also Appium "accessibility id").
// The visible text is left untouched, so getText() returns what the user sees.
export function tid(id) {
  if (Platform.OS === 'android') {
    return { testID: id, accessibilityLabel: id };
  }
  return { testID: id };
}
