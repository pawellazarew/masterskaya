import SwiftUI

enum CatalogRoute: Hashable {
    case saved
    case piece(String)
}

struct CatalogView: View {
    @AppStorage("savedPieces") private var savedPieces = ""
    @State private var category = Category.all
    @State private var path: [CatalogRoute] = []

    private let catalog = Result { try Piece.load() }

    private var saved: Set<String> { Set(savedPieces.split(separator: ",").map(String.init)) }
    private var pieces: [Piece] { (try? catalog.get()) ?? [] }

    var body: some View {
        NavigationStack(path: $path) {
            ScrollView {
                VStack(alignment: .leading, spacing: 16) {
                    Text("Мастерская")
                        .font(.system(.largeTitle, design: .serif, weight: .semibold))
                        .foregroundStyle(StudioStyle.ink)
                        .accessibilityAddTraits(.isHeader)
                    PiecePhoto(id: "studio", ratio: 2.2)
                    filters
                    Divider()
                    switch catalog {
                    case .success:
                        PieceGrid(
                            pieces: pieces.filter { category == .all || $0.category == category },
                            saved: saved,
                            toggle: toggle
                        )
                    case .failure:
                        ContentUnavailableView("Каталог недоступен", systemImage: "tray")
                    }
                }
                .padding(.horizontal, 20)
                .padding(.bottom, 24)
            }
            .background(StudioStyle.paper.ignoresSafeArea())
            .toolbar {
                ToolbarItem(placement: .primaryAction) {
                    NavigationLink(value: CatalogRoute.saved) {
                        Label("Избранное", systemImage: saved.isEmpty ? "heart" : "heart.fill")
                            .labelStyle(.iconOnly)
                            .foregroundStyle(StudioStyle.accent)
                    }
                }
            }
            .navigationBarTitleDisplayMode(.inline)
            .navigationDestination(for: CatalogRoute.self) { route in
                switch route {
                case .saved:
                    savedView
                case .piece(let id):
                    if let piece = pieces.first(where: { $0.id == id }) {
                        PieceDetail(piece: piece, isSaved: saved.contains(id), toggle: { toggle(id) })
                    }
                }
            }
        }
        .tint(StudioStyle.accent)
    }

    private var filters: some View {
        ScrollView(.horizontal) {
            HStack(spacing: 8) {
                ForEach(Category.allCases) { option in
                    let selected = option == category
                    Button {
                        category = option
                    } label: {
                        Text(option.title)
                            .font(.subheadline.weight(.medium))
                            .foregroundStyle(selected ? StudioStyle.onAccent : StudioStyle.ink)
                            .padding(.horizontal, 14)
                            .padding(.vertical, 8)
                            .background {
                                Capsule().fill(selected ? StudioStyle.accent : .clear)
                            }
                            .overlay {
                                Capsule().strokeBorder(selected ? .clear : StudioStyle.border)
                            }
                            .frame(minHeight: 44)
                            .contentShape(.rect)
                    }
                    .buttonStyle(.plain)
                    .accessibilityAddTraits(selected ? [.isSelected] : [])
                }
            }
        }
        .scrollIndicators(.hidden)
    }

    private var savedView: some View {
        let items = pieces.filter { saved.contains($0.id) }

        return Group {
            if items.isEmpty {
                ContentUnavailableView {
                    Label("Вы ещё ничего не сохранили", systemImage: "heart")
                } actions: {
                    Button("Открыть каталог") { path.removeAll() }
                        .buttonStyle(.borderedProminent)
                }
            } else {
                ScrollView {
                    PieceGrid(pieces: items, saved: saved, toggle: toggle)
                        .padding(20)
                }
            }
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity)
        .background(StudioStyle.paper.ignoresSafeArea())
        .navigationTitle("Избранное")
        .navigationBarTitleDisplayMode(.inline)
    }

    private func toggle(_ id: String) {
        var next = saved
        if next.remove(id) == nil {
            next.insert(id)
        }
        savedPieces = next.sorted().joined(separator: ",")
    }
}
