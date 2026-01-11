//
// Created by Thaddeus Ojike on 10/01/2026.
//

import GopodKmpSharedKit
import Foundation

public class LabConfig: ObservableObject {
    public let manager = Manager()

    @Published
    public var uiState = UiState.companion.initial

    @MainActor
    public func activate() async {
        for await uiState in manager.uiState {
            self.uiState = uiState
        }
    }

    public init() { }
}