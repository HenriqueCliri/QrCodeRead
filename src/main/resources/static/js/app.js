const generateForm = document.getElementById('generate-form');
const qrOutput = document.getElementById('qr-output');
const qrImage = document.getElementById('qr-image');
const startScanButton = document.getElementById('start-scan');
const scanFeedback = document.getElementById('scan-feedback');
const refreshButton = document.getElementById('refresh');
const shipmentsBody = document.getElementById('shipments-body');

let scanner;

async function generateQrCode(event) {
  event.preventDefault();

  const payload = {
    productName: document.getElementById('productName').value,
    productCode: document.getElementById('productCode').value,
    quantity: Number(document.getElementById('quantity').value)
  };

  const response = await fetch('/api/shipments/qrcode', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload)
  });

  if (!response.ok) {
    scanFeedback.textContent = 'Erro ao gerar QR Code.';
    return;
  }

  const data = await response.json();
  qrImage.src = `data:image/png;base64,${data.qrCodeBase64}`;
  qrOutput.classList.remove('hidden');
}

async function registerShipment(decodedText) {
  const response = await fetch('/api/shipments/scan', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ qrCodeContent: decodedText })
  });

  if (!response.ok) {
    scanFeedback.textContent = 'QR Code inválido ou erro ao registrar envio.';
    return;
  }

  const shipment = await response.json();
  scanFeedback.textContent = `Envio registrado: ${shipment.productName} (${shipment.quantity})`;
  await loadShipments();
}

async function loadShipments() {
  const response = await fetch('/api/shipments');
  const shipments = await response.json();

  shipmentsBody.innerHTML = '';
  shipments.forEach((shipment) => {
    const row = document.createElement('tr');
    row.innerHTML = `
      <td>${shipment.id}</td>
      <td>${shipment.productName}</td>
      <td>${shipment.productCode}</td>
      <td>${shipment.quantity}</td>
      <td>${new Date(shipment.scannedAt).toLocaleString('pt-BR')}</td>
    `;
    shipmentsBody.appendChild(row);
  });
}

function startScanner() {
  if (!window.Html5Qrcode) {
    scanFeedback.textContent = 'Biblioteca de leitura de QR não foi carregada.';
    return;
  }

  if (!scanner) {
    scanner = new Html5Qrcode('reader');
  }

  scanner.start(
    { facingMode: 'environment' },
    { fps: 10, qrbox: 250 },
    async (decodedText) => {
      await registerShipment(decodedText);
      await scanner.stop();
    },
    () => {
    }
  ).catch(() => {
    scanFeedback.textContent = 'Não foi possível acessar a câmera.';
  });
}

generateForm.addEventListener('submit', generateQrCode);
startScanButton.addEventListener('click', startScanner);
refreshButton.addEventListener('click', loadShipments);

loadShipments();
