import hashlib

import pytest

from app.storage.interface import (
    ObjectAlreadyExistsError,
    ObjectNotFoundError,
    UnsafeStorageKeyError,
)
from app.storage.local import LocalFilesystemStorage


async def _chunks(data: bytes):
    for i in range(0, len(data), 5):
        yield data[i : i + 5]


async def test_put_get_delete_and_sha256(tmp_path):
    storage = LocalFilesystemStorage(tmp_path)
    payload = b"Mealth synthetic test document bytes"
    expected_sha = hashlib.sha256(payload).hexdigest()

    meta = await storage.put_stream(
        "fam1/doc1.pdf", _chunks(payload), content_type="application/pdf"
    )
    assert meta.content_length == len(payload)
    assert meta.sha256 == expected_sha
    assert await storage.exists("fam1/doc1.pdf")

    stream = await storage.get_stream("fam1/doc1.pdf")
    read_back = b"".join([c async for c in stream])
    assert read_back == payload

    await storage.delete("fam1/doc1.pdf")
    assert not await storage.exists("fam1/doc1.pdf")


async def test_rejects_path_traversal(tmp_path):
    storage = LocalFilesystemStorage(tmp_path)
    for bad_key in ["../secret.txt", "a/../../b.txt", "/etc/passwd", ""]:
        with pytest.raises(UnsafeStorageKeyError):
            await storage.put_stream(bad_key, _chunks(b"x"))


async def test_rejects_duplicate_key_without_overwrite(tmp_path):
    storage = LocalFilesystemStorage(tmp_path)
    await storage.put_stream("fam1/dup.pdf", _chunks(b"first"))
    with pytest.raises(ObjectAlreadyExistsError):
        await storage.put_stream("fam1/dup.pdf", _chunks(b"second"))


async def test_missing_object_raises_not_found(tmp_path):
    storage = LocalFilesystemStorage(tmp_path)
    with pytest.raises(ObjectNotFoundError):
        await storage.get_stream("fam1/missing.pdf")
