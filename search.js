let images = [];

fetch("features.csv")
    .then(response => response.text())
    .then(text => {
        let rows = text.trim().split("\n");

        for (let i = 1; i < rows.length; i++) {
            let data = rows[i].split(",");

            images.push({
                name: data[0],
                red: Number(data[1]),
                green: Number(data[2]),
                blue: Number(data[3])
            });
        }

        let pictures = document.querySelectorAll("#gallery img");

        pictures.forEach(pic => {
            pic.style.cursor = "pointer";
            pic.onclick = function() {
                search(pic.src.split("/").pop());
            };
        });
    });

function search(name) {
    let selected = images.find(img => img.name === name);
    let results = [];

    for (let img of images) {
        if (img.name !== name) {
            let r = img.red - selected.red;
            let g = img.green - selected.green;
            let b = img.blue - selected.blue;

            let distance = Math.sqrt(r*r + g*g + b*b);

            results.push({
                name: img.name,
                distance: distance
            });
        }
    }

    results.sort((a, b) => a.distance - b.distance);

    let output = document.getElementById("results");
    output.innerHTML = "<h2>Most Similar Images ♡</h2>";

    for (let i = 0; i < 5; i++) {
        output.innerHTML +=
            '<div style="display:inline-block">' +
            '<img src="images/' + results[i].name + '">' +
            '<p>Rank ' + (i + 1) + '</p>' +
            '<p>Distance: ' + results[i].distance.toFixed(2) + '</p>' +
            '</div>';
    }
}
