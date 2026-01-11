import SwiftUI
import GopodKmpSharedKit

struct ContentView: View {
    @StateObject private var config = LabConfig()
    
    var body: some View {
        VStack {
            ForEach(config.uiState.responses, id: \.self) { response in
                Text(response)
            }

            if config.uiState.isLoading {
                Text("Fetching...")
            }
            
            Button("Fetch Data") {
                config.manager.fetch()
            }
            .buttonStyle(.borderedProminent)
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .top)
        .padding()
        .scrollDisabled(false)
        .task {
            await config.activate()
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
