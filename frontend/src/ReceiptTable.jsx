function ReceiptTable({ receipts, onApprove }) {
  return (
    <div>
      <h2>Koliler</h2>
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Ürün</th>
            <th>Adet</th>
            <th>Durum</th>
          </tr>
        </thead>
        <tbody>
          {receipts.map(receipt => (
            <tr key={receipt.id}>
              <td>{receipt.id}</td>
              <td>{receipt.product.name}</td>
              <td>{receipt.quantity}</td>
              <td>
                {receipt.status === 'APPROVED'
                  ? <span className="badge success">Onaylandı</span>
                  : <button onClick={() => onApprove(receipt.id)}>Onayla</button>}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

export default ReceiptTable