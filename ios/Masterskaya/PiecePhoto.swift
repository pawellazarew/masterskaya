import SwiftUI
import UIKit

struct PiecePhoto: View {
    private static let images = NSCache<NSString, UIImage>()

    let id: String
    let ratio: CGFloat

    var body: some View {
        Rectangle()
            .fill(StudioStyle.border)
            .aspectRatio(ratio, contentMode: .fit)
            .overlay {
                if let image = Self.photo(id: id) {
                    Image(uiImage: image)
                        .resizable()
                        .scaledToFill()
                }
            }
            .clipShape(.rect(cornerRadius: 10))
            .accessibilityHidden(true)
    }

    private static func photo(id: String) -> UIImage? {
        let key = id as NSString
        if let image = images.object(forKey: key) { return image }
        guard let url = Bundle.main.url(forResource: id, withExtension: "jpg", subdirectory: "shared/assets"),
              let image = UIImage(contentsOfFile: url.path) else { return nil }

        images.setObject(image, forKey: key)
        return image
    }
}
