import Foundation

enum Category: String, CaseIterable, Decodable, Identifiable {
    case all, mugs, bowls, vases

    var id: String { rawValue }

    var title: String {
        switch self {
        case .all: "Все"
        case .mugs: "Кружки"
        case .bowls: "Миски"
        case .vases: "Вазы"
        }
    }
}

struct Piece: Decodable, Identifiable {
    let id: String
    let category: Category
    let name: String
    let price: Int
    let description: String
    let size: String
    let finish: String

    var formattedPrice: String {
        price.formatted(.number.locale(Locale(identifier: "ru_RU"))) + " ₽"
    }

    static func load() throws -> [Self] {
        guard let url = Bundle.main.url(forResource: "catalog", withExtension: "json", subdirectory: "shared") else {
            throw CocoaError(.fileNoSuchFile)
        }
        return try JSONDecoder().decode([Self].self, from: Data(contentsOf: url))
    }
}
