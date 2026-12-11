import SwiftUI
import UIKit

enum StudioStyle {
    static let paper = color(light: 0xF7F1E8, dark: 0x211B18)
    static let ink = color(light: 0x30241E, dark: 0xF4E9DD)
    static let secondary = color(light: 0x66544B, dark: 0xCCB7A9)
    static let accent = color(light: 0x9F412B, dark: 0xFFA789)
    static let onAccent = color(light: 0xFFFFFF, dark: 0x30241E)
    static let border = color(light: 0xB7A79B, dark: 0x8B7668)

    private static func color(light: UInt32, dark: UInt32) -> Color {
        Color(uiColor: UIColor { traits in
            let hex = traits.userInterfaceStyle == .dark ? dark : light
            return UIColor(
                red: Double((hex >> 16) & 255) / 255,
                green: Double((hex >> 8) & 255) / 255,
                blue: Double(hex & 255) / 255,
                alpha: 1
            )
        })
    }
}
