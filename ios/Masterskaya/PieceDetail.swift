import SwiftUI

struct PieceDetail: View {
    let piece: Piece
    let isSaved: Bool
    let toggle: () -> Void

    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 16) {
                PiecePhoto(id: piece.id, ratio: 1)
                Text(piece.name)
                    .font(.system(.largeTitle, design: .serif, weight: .semibold))
                    .accessibilityAddTraits(.isHeader)
                Text(piece.formattedPrice)
                    .font(.title2.weight(.semibold))
                    .foregroundStyle(StudioStyle.accent)
                Text(piece.description)
                    .font(.body)
                    .foregroundStyle(StudioStyle.secondary)
                    .fixedSize(horizontal: false, vertical: true)
                Divider()
                LabeledContent("Размер", value: piece.size)
                LabeledContent("Покрытие", value: piece.finish)
                Button(action: toggle) {
                    Label(isSaved ? "Убрать из избранного" : "В избранное", systemImage: isSaved ? "heart.fill" : "heart")
                        .font(.headline)
                        .multilineTextAlignment(.center)
                        .foregroundStyle(StudioStyle.onAccent)
                        .frame(maxWidth: .infinity, minHeight: 50)
                        .padding(.horizontal, 12)
                        .background(StudioStyle.accent, in: .rect(cornerRadius: 12))
                        .contentShape(.rect)
                }
                .buttonStyle(.plain)
                .padding(.top, 6)
            }
            .foregroundStyle(StudioStyle.ink)
            .padding(.horizontal, 20)
            .padding(.bottom, 24)
        }
        .background(StudioStyle.paper)
        .navigationBarTitleDisplayMode(.inline)
    }
}
