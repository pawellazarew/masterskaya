import SwiftUI

struct PieceGrid: View {
    @Environment(\.dynamicTypeSize) private var typeSize

    let pieces: [Piece]
    let saved: Set<String>
    let toggle: (String) -> Void

    var body: some View {
        let columns = Array(repeating: GridItem(.flexible(), spacing: 12), count: typeSize.isAccessibilitySize ? 1 : 2)

        LazyVGrid(columns: columns, alignment: .leading, spacing: 24) {
            ForEach(pieces) { piece in
                let isSaved = saved.contains(piece.id)

                NavigationLink(value: CatalogRoute.piece(piece.id)) {
                    VStack(alignment: .leading, spacing: 5) {
                        PiecePhoto(id: piece.id, ratio: 1)
                        Text(piece.name)
                            .font(.headline)
                            .padding(.top, 4)
                        Text(piece.formattedPrice)
                            .font(.subheadline)
                            .foregroundStyle(StudioStyle.secondary)
                    }
                    .foregroundStyle(StudioStyle.ink)
                    .frame(maxWidth: .infinity, alignment: .leading)
                    .contentShape(.rect)
                }
                .buttonStyle(.plain)
                .overlay(alignment: .topTrailing) {
                    Button(action: { toggle(piece.id) }) {
                        Image(systemName: isSaved ? "heart.fill" : "heart")
                            .font(.system(size: 17, weight: .semibold))
                            .foregroundStyle(StudioStyle.accent)
                            .frame(width: 36, height: 36)
                            .background(StudioStyle.paper, in: .circle)
                            .frame(width: 44, height: 44)
                            .contentShape(.rect)
                    }
                    .buttonStyle(.plain)
                    .accessibilityLabel(isSaved ? "Убрать из избранного: \(piece.name)" : "В избранное: \(piece.name)")
                    .padding(3)
                }
            }
        }
    }
}
