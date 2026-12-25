# ROBO-FOUGHTO

A landscape-first 3D autonomous robot arena built for mobile browsers.

## Play

After GitHub Pages deploys successfully, open the Pages URL shown in the repository's **Settings → Pages** or in the **Deploy to GitHub Pages** workflow run.

## Controls

- Use the Arena / Robots / Ability Lab tabs.
- Select Free For All, 1 vs 1, or 2 vs 2 Teams.
- Press Start Battle. Fighters make their own movement and ability decisions.
- Use ½×, 1× and 2× to change simulation speed.
- Turn sound on after loading; sound effects are synthesized locally with Web Audio.
- Create robots in the Hangar.
- In Ability Lab, describe an ability and compose it. The offline composer maps descriptions to supported game mechanics such as energy pulse, gravity field, phase dash, shield and repair.
- Save abilities to the local library, then equip them from the Robots screen.

## Important about the ability composer

Version 0.1 uses an offline intent parser and a safe set of game mechanics. It does not call a cloud AI model and does not need an API key. It is a working first pass, not a general-purpose LLM; prompts outside its supported mechanics will be interpreted as a standard energy pulse. A future model connection can replace the local parser.

## Performance

The arena uses procedural Three.js geometry and locally synthesized audio. It caps device pixel ratio to reduce GPU load. Three.js is loaded from jsDelivr, so the first launch requires an internet connection.

## Development

The project is intentionally kept as a single `index.html` so it is easy to edit from a phone. GitHub Pages deploys it automatically when changes are pushed to `main`.

## License

No license has been selected yet.