# ROBO-FOUGHTO

A landscape-first 3D autonomous robot arena built for mobile browsers.

## Play

After GitHub Pages is enabled, open the Pages URL shown in **Settings → Pages** or in the successful **Deploy to GitHub Pages** workflow run.

## Battle features

- Free For All, 1 vs 1 and 2 vs 2 team modes.
- Autonomous fighters with aggressive, tactical, guardian and trickster personalities.
- Robot hangar, ability loadouts, health telemetry, elimination counter and simulation speed controls.
- Three.js 3D arena, procedural robot models and synthesized sound effects.
- Mobile-first landscape layout.

## Ability Architect

Describe an ability in the Ability Lab and choose one of two paths:

1. **Offline Compose** — works without an AI service. It interprets common ability ideas locally and maps them to the built-in game mechanics.
2. **AI Generate** — sends the description to an OpenAI-compatible chat-completions endpoint that you configure. The model returns a structured ability definition which is validated and converted into an in-game ability.

Supported mechanics: radial pulse, gravity pull, phase dash, shield, repair, directional beam, meteor strike and energy siphon. The combat AI can decide when to use equipped offensive, mobility, defensive and recovery abilities.

### Connecting an AI model

In Ability Lab, open **AI Connection Settings** and enter:
- The provider's full chat-completions API URL.
- The exact model ID provided by that service.
- An API key if the service requires one.

The app uses a standard JSON chat-completions request. It does not bundle an AI model or provide unlimited free inference. Provider accounts, free quotas, API keys, usage charges and browser CORS rules depend on the service you choose. Never put a private API key into a public GitHub file or share it with anyone. The key is held in the current browser tab session; the endpoint and model name are saved locally on that device.

AI-generated abilities are restricted to the supported mechanics and bounded stats. The model does not generate executable JavaScript.

## Privacy and network use

- The battle simulation and sound effects run locally in the browser.
- Offline Compose runs locally.
- AI Generate sends the ability prompt and model request to the endpoint you entered.
- Three.js is loaded from jsDelivr, so the first game launch requires internet access.

## Performance

The renderer caps device pixel ratio to reduce GPU load. Lower browser display resolution or close other heavy apps if the phone struggles. The arena is designed to be lightweight, but performance depends on the device and browser.

## Development

The game is intentionally kept in a single `index.html` for easier editing from a phone. GitHub Pages deployment is configured through `.github/workflows/pages.yml`.

## License

No license has been selected yet.
